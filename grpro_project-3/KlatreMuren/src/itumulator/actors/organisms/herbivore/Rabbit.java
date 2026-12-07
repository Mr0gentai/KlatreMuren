package itumulator.actors.organisms.herbivore;

import java.awt.Color;
import java.util.*;
import itumulator.executable.*;
import itumulator.actors.organisms.Animals;
import itumulator.actors.terrainObjects.Grass;
import itumulator.actors.terrainObjects.RabbitHole;
import itumulator.simulator.Actor;
import itumulator.world.World;
import itumulator.world.Location;


public class Rabbit extends Animals implements Actor, DynamicDisplayInformationProvider {
    
    private RabbitHole home;
    private boolean inHole;
    private boolean sleeping;
    
    public Rabbit(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy);
        this.inHole = false;
        this.sleeping = false;
        this.old = 10;
        this.viewDistance = 2;
        this.maxEnergy = 30-age; // Assuming a default energy level
    }
        /* hvis kanin er ældre end 1 år sætte
        den til stor kanin samt checker om den sover
        det samme med lille kanin */

    @Override
    public DisplayInformation getInformation() {
        if (age > 1) {
        if (sleeping == false) {
            return new DisplayInformation(Color.gray, "rabbit-large.png"); }
            else {
                return new DisplayInformation(Color.gray, "rabbit-sleeping.png");
            }
    }
        else {
            if (sleeping == false)
            return new DisplayInformation(Color.gray, "rabbit-small.png");
            else {
                return new DisplayInformation(Color.gray, "rabbit-small-sleeping.png");
            }
        }
    }

    /* alt der sker i tic i verden skal skrives 
    her i void act*/
    @Override
    public void act(World world) {
        if (inHole == false) {
            energy = energy - 1;
        }
    
        hungerGrows();
        // hej det er test for T2-true

        if (world.getCurrentTime() == 0) {
            aging();
        }
        // kanin dør hvis den er ældre end 10 år, og der er en tilfældig chance for at den dør
        if (age > old) {
            for (int i = 0 ; i < rn.nextInt(age-old)+1; i++) {
                animalDie(world);
            }
            
        }

        if (hunger > 12) {
            animalDie(world);
            return;
        }

        if (energy <= 0) {
            animalDie(world);
            return;
        }
    
        if (world.isDay()) {
            awake();
            if (hunger > 5) {
            if (standingOnGrass(world) == true) {
                eatGrass(world);
                energy = energy + 5;
                if (energy > maxEnergy) {
                    energy = maxEnergy;
                }
            } else {
                moveTowardsGrass(world);
            }
            } else {
                moveRandomly(world);
            }
        }
 
        // kanin parrer hvis de står ved siden af hinanden og der er et tomt felt.
        Location current = world.getLocation(this);
        for (Location tile : world.getSurroundingTiles(current)) {
            Object neighbour = world.getTile(tile);
            if (neighbour instanceof Rabbit) {
                Rabbit otherRabbit = (Rabbit) neighbour;
                if (otherRabbit.getAge() > 1) {

                    // 10% chance to breed

                    if (rn.nextInt(100) < 10) { 
                        for (int i = 0; i < rn.nextInt(3) + 1; i++) { // 1-3 baby rabbits
                        breed(world);
                        }
                    }
                }
                break;
            }
        }

        if (world.isNight()) {
            moveToHole(world);
            
        }

        if (world.isNight()) {
            inHole(world);
            inHole = true;
        }

        if (world.isDay()) {
            outofHole(world);
            inHole = false;
            energy = energy + 10;
            if (energy > maxEnergy) {
                energy = maxEnergy;
            }
        }

        if (world.isDay()) {
            digsHole(world);
        }
        
    }

    // her starter funcktions kald

    private boolean standingOnGrass(World world) {
        Location current = world.getLocation(this);
        return world.containsNonBlocking(current) && world.getNonBlocking(current) instanceof Grass;
    }

    private void moveTowardsGrass(World world) {
        Location current = world.getLocation(this);
        Location target = null;
        int nearestDistance = Integer.MAX_VALUE;
        for (Location tile : world.getSurroundingTiles(current, viewDistance)) {
            if (world.containsNonBlocking(tile) && world.getNonBlocking(tile) instanceof Grass) {
                int distance = distance(tile, current);
                if (distance < nearestDistance || (distance == nearestDistance && rn.nextBoolean())) {
                    target = tile;
                    nearestDistance = distance;
                }
            }
        }

        if (target == null) {
            super.moveRandomly(world);
            return;
        }

        List<Location> steps = new ArrayList<>();
        for (Location tile : world.getEmptySurroundingTiles(current)) {
            if (distance(tile, target) < distance(current, target)) {
                steps.add(tile);
            }
        }

        if (!steps.isEmpty()) {
            world.move(this, steps.get(rn.nextInt(steps.size())));
        } else {
            super.moveRandomly(world);
        }
    }

    private void moveToHole(World world) {
        if (home != null) {
            Location current = world.getLocation(this);
            Location holeLocation = world.getLocation(home);
            List<Location> steps = new ArrayList<>();
            for (Location tile : world.getEmptySurroundingTiles(current)) {
                if (distance(tile, holeLocation) < distance(current, holeLocation)) {
                    steps.add(tile);
                }
            }
            if (!steps.isEmpty()) {
                world.move(this, steps.get(rn.nextInt(steps.size())));
            }
        }
    }
    
    private void inHole(World world) {
            Location current = world.getLocation(this);
            Location holeLocation = world.getLocation(home);
            if (current.equals(holeLocation)) {
                world.delete(this);
            }
        
    }

    private void outofHole(World world) {
    
        Location current = world.getLocation(this);
        Location holeLocation = world.getLocation(home);
        if (current.equals(holeLocation)) {
            List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
            if (!available.isEmpty()) {
                world.move(this, available.get(rn.nextInt(available.size())));
            }
            
        }
    }


    private int distance(Location first, Location second) {
        return Math.max(
                Math.abs(first.getX() - second.getX()),
                Math.abs(first.getY() - second.getY()));
    }

    public void digsHole(World world) {
        Location location = world.getLocation(this);
        home = new RabbitHole(world, location, false);
    }

    // kaniner parrer sig og skaber nye kaniner
    public void breed(World world) {
        if (age > 1 && hunger < 5) {
            Location current = world.getLocation(this);
            List<Location> emptyTiles = new ArrayList<>(world.getEmptySurroundingTiles(current));
            if (!emptyTiles.isEmpty()) {
                Location availablespot = emptyTiles.get(rn.nextInt(emptyTiles.size()));
                Rabbit babyRabbit = new Rabbit(world, availablespot, true, 0, 10);
                world.setTile(availablespot, babyRabbit);
            }
        }
    }
    
    void eatGrass(World world) {
        hunger = hunger - 8;
        Location current = world.getLocation(this);
        Object grass = world.getNonBlocking(current);
        if (grass instanceof Grass) {
            world.delete(grass);
        }
    }

    // call funktions for hole 
    void sleep() {
        sleeping = true;
    }

    void awake() {
        sleeping = false;
    }
}
