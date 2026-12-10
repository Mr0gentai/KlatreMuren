package itumulator.actors.organisms.herbivore;

import java.awt.Color;
import java.util.*;
import itumulator.executable.*;
import itumulator.actors.organisms.Animals;
import itumulator.actors.terrainObjects.Grass;
import itumulator.actors.terrainObjects.RabbitHole;
import itumulator.world.World;
import itumulator.world.Location;

public class Rabbit extends Animals {
    private RabbitHole home;
    private boolean inHole;
    private boolean sleeping;

    
    public Rabbit(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy, 50, 3);
        this.inHole = false;
        this.sleeping = false;
        this.viewDistance = 2;
        this.maxEnergy = maxEnergy - age; // Assuming a default energy level
        this.weight = 0.1+4*(1 - Math.pow(Math.E, -0.6*age));
    }
        /* hvis kanin er ældre end 1 år sætte
        den til stor kanin samt checker om den sover
        det samme med lille kanin */

    @Override
    public DisplayInformation getInformation() {
        if (isInfected()) {
            if (age > 1) {
        if (sleeping == false) {
            return new DisplayInformation(Color.gray, "rabbit-large-fungi"); }
            else {
                return new DisplayInformation(Color.gray, "rabbit-fungi-sleeping");
            }
        }
        else {
            if (sleeping == false) {
            return new DisplayInformation(Color.gray, "rabbit-fungi-small");
        }
            else {
                return new DisplayInformation(Color.gray, "rabbit-fungi-small-sleeping");
            }
        }
    }
        else {

        if (age > 1) {
        if (sleeping == false) {
            return new DisplayInformation(Color.gray, "rabbit-large"); }
            else {
                return new DisplayInformation(Color.gray, "rabbit-sleeping");
            }
    }
        else {
            if (sleeping == false)
            return new DisplayInformation(Color.gray, "rabbit-small");
            else {
                return new DisplayInformation(Color.gray, "rabbit-small-sleeping");
            }
        }
    }
    }

    /* alt der sker i tic i verden skal skrives 
    her i void act*/
    @Override
    public void act(World world) {
        super.act(world);

        if (inHole == false) {
            energy = energy - 1;
        }

        if (inHole) {
            if (world.isNight()) {
                return;
            }
            outofHole(world);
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
                        animalBreed(world);
                        }
                    }
                }
                break;
            }
        }
        
    }

    protected void eat(World world) {
        Location current = world.getLocation(this);
        Object grass = world.getNonBlocking(current);
        if (grass instanceof Grass) {
            world.delete(grass);
            energy = energy + 5;
            if (energy > maxEnergy) {
                energy = maxEnergy;
            }
        }
    }

    protected void dayBehaviour(World world) {

        // skal kun grave et hul hvis den ikke allerede ejer et hul.
        if (world.isDay() && home == null) {
            digsHole(world);
        }

        if (world.isDay()) {
            energy = energy + 25;
            if (energy > maxEnergy) {
                energy = maxEnergy;
            }
        }

        if (world.isDay()) {
            awake();
            if (energy > 10) {
            if (standingOnGrass(world) == true) {
                eat(world);
                energy = energy + 5;
                if (energy > maxEnergy) {
                    energy = maxEnergy;
                }
            } else {
                // moveTowardsGrass(world);
            }
            } else {
                super.moveRandomly(world);
            }
        }

        if (world.isDay()) {
            awake();
            if (energy > 10) {
            if (standingOnGrass(world) == true) {
                eat(world);
                energy = energy + 5;
                if (energy > maxEnergy) {
                    energy = maxEnergy;
                }
            } else {
                moveTowardsGrass(world);
            }
            } else {
                super.moveRandomly(world);
            }
        }


    }

    protected void nightBehaviour(World world) {
        if (world.isNight() && inHole == false) {
            inHole(world);
        }

        if (world.isNight() && inHole == false && home != null) {
            moveToHole(world);
            
        }
        else {
            moveRandomly(world);

            digsHole(world);
        }

    }

    // her starter funcktions kald

    private boolean standingOnGrass(World world) {
        Location current = world.getLocation(this);
        return world.containsNonBlocking(current) && world.getNonBlocking(current) instanceof Grass;
    }

    private void moveTowardsGrass(World world) {
        Grass grass = findClosest(world, Grass.class);
        if (grass != null) {
            moveTowards(world, world.getLocation(grass));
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
            if (home == null) {
                return;
            }

            Location current = world.getLocation(this);
            Location holeLocation = world.getLocation(home);
            if (current.equals(holeLocation)) {
                world.remove(this);
                inHole = true;
            }
        
    }

    private void outofHole(World world) {
        if (home == null || !inHole) {
            return;
        }

        Location holeLocation = world.getLocation(home);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(holeLocation));
        if (available.isEmpty()) {
            return;
        }

        world.setTile(available.get(rn.nextInt(available.size())), this);
        inHole = false;
    }

    public void digsHole(World world) {
        if (home == null && world.containsNonBlocking(world.getLocation(this)) == false) {
            Location location = world.getLocation(this);
            home = new RabbitHole(world, location, false);
        }
    }

    // kaniner parrer sig og skaber nye kaniner
    @Override 
    public Location animalBreed(World world) {
        Location availablespot = super.animalBreed(world);
        if (availablespot == null) {
            return null;
        }
        new Rabbit(world, availablespot, false, 0, energyConsumption);
        return availablespot;
    }

    // call funktions for hole 
    void sleep() {
        sleeping = true;
    }

    void awake() {
        sleeping = false;
    }
}