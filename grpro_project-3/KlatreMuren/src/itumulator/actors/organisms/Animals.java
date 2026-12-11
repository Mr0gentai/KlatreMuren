package itumulator.actors.organisms;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import itumulator.actors.ObjectActor;
import itumulator.actors.terrainObjects.Carcass;
import itumulator.actors.terrainObjects.RabbitHole;
import itumulator.actors.terrainObjects.Wolfden;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Animals extends Organism {
    protected Random rn = new Random();

    protected int energy;
    protected int maxEnergy;
    protected int viewDistance;
    private boolean infected;
    protected double weight;
    protected ArrayList<Class<? extends ObjectActor>> preyList = new ArrayList<>();

    protected int energyConsumption = 10;

    public Animals(World world, Location location, Boolean isRandom,int age, int energy, int maxEnergy, int viewDistance) {
        super(world, location, isRandom, false, age);
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.viewDistance = viewDistance;
        this.infected = false;
    }

    protected void moveRandomly(World world) {
        Location current = world.getLocation(this);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
        available.add(current);
            if (isOnMap(world) == true) {
            world.move(this, available.get(this.rn.nextInt(available.size())));
            }
        }
    
        @Override
        public void act(World world) {

        if(!world.contains(this)) {
            return;
        
        }
        

        if(world.getCurrentTime() == 0) {
            ageingAndEnergyConsumption();
        }

        if (shouldDie(world)) {
            die(world);
            return;
        }
    
        if(world.isNight()) {
            nightBehaviour(world);
        } else { 
            dayBehaviour(world);
        }
    }

    protected abstract void eat(World world);

    protected abstract void dayBehaviour(World world);

    protected abstract void nightBehaviour(World world);

    @Override
    protected boolean shouldDie(World world) {
        if (energy <= 0) {
            return true;
        }
        if (world.getCurrentTime() != 0) {
            return false;
        }
        return rn.nextInt(1, 101) >= 99 - age;
    }

    protected void ageingAndEnergyConsumption() {
        aging();
        energy--;
        maxEnergy -= 2;
    }
    
    public Location animalBreed(World world) {

        if (age > 1 && energy > energyConsumption) {

            Location current = world.getLocation(this);
            List<Location> emptyTiles = new ArrayList<>(world.getEmptySurroundingTiles(current));
            if (!emptyTiles.isEmpty()) {
                Location availablespot = emptyTiles.get(rn.nextInt(emptyTiles.size()));
                energy = energy - energyConsumption; 
                return availablespot;
            }
        }
        return null;
    }
    
    protected void increaseEnergy(int amount) {
        energy = Math.min(energy + amount, maxEnergy);
    }

    protected boolean eatCarcass(World world, int energyAmount) {
        Location current = world.getLocation(this);
        if (current == null) {
            return false;
        }

        Object currentObject = world.getNonBlocking(current);
        if (currentObject instanceof Carcass) {
            ((Carcass) currentObject).Takebite();
            increaseEnergy(energyAmount);
            return true;
        }

        for (Location tile : world.getSurroundingTiles(current)) {
            Object object = world.getNonBlocking(tile);
            if (object instanceof Carcass) {
                ((Carcass) object).Takebite();
                increaseEnergy(energyAmount);
                return true;
            }
        }
        return false;
    }

    public boolean isInfected() {
        return infected;
    }

    public void setInfected(boolean infected) {
        this.infected = infected;
    }

    public double getWeight() {
        return weight;
    }

    // Animal removes itself from the world and spawns a corpse with its weight
    @Override
    public void die(World world) {
        Location location = null;

        if (isOnMap(world)) {
            location = world.getLocation(this);
        }

        world.delete(this);
        if(location == null) {
            return;
        } else {
            if (world.containsNonBlocking(location)) {
                Object terrain = world.getNonBlocking(location);
                if (!(terrain instanceof RabbitHole) && !(terrain instanceof Wolfden)) {
                    world.delete(terrain);
                }
            }
            if (weight > 0) {
                new Carcass(world, location, false, weight);
            }
        }
    }

    // Animals will hunt to secure food
    protected boolean kill(World world) {
        Location location = world.getLocation(this);

        if(location == null) {
            return false;
        }
        for (Location tile : world.getSurroundingTiles(location)) {
            Object prey = world.getTile(tile);
            if (prey != null && prey != this && preyList.contains(prey.getClass())&& prey instanceof Animals) {
                if (fight(world, prey)) {
                    ((Animals) prey).die(world);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    protected boolean fight(World world, Object prey) {
        return rn.nextInt(100) < 50; //chancen for at dræbe
    }

    protected void moveTowards(World world, Location location) {
        Location current = world.getLocation(this);
        if (location == null || current == null) {
            moveRandomly(world);
            return;
        }

        List<Location> steps = new ArrayList<>();
        for (Location tile : world.getEmptySurroundingTiles(current)) {
            if (distance(tile, location) < distance(current, location)) {
                steps.add(tile);
            }
        }

        if (!steps.isEmpty()) {
            world.move(this, steps.get(rn.nextInt(steps.size())));
        } else {
            moveRandomly(world);
        }
    }
    
    protected int distance(Location first, Location second) {
        return Math.max(
                Math.abs(first.getX() - second.getX()),
                Math.abs(first.getY() - second.getY()));
    }

    //Finds the closest given object. Takes all objects.
    protected <T> T findClosest(World world, Class<T> type) {
        Location current = world.getLocation(this);
        T best = null;
        int bestDist = Integer.MAX_VALUE;
        for(Location tile : world.getSurroundingTiles(current, viewDistance)) {
            for(Object o : new Object[] {
                world.getTile(tile), world.getNonBlocking(tile)
            }) {
                if(type.isInstance(o) && distance(current, tile) < bestDist) {
                   best = type.cast(o);
                   bestDist = distance(current, tile);
                }
            }
        }
    
        return best;
    }

    public  int getEnergy(){
        return energy;        
    }

}