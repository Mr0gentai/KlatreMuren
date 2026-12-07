import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.World;

public abstract class Animals extends objectactor implements Actor, DynamicDisplayInformationProvider {

    private int age;
    private int old; // when the animal is considered old and have a chance to die
    private int hunger;
    private int energy;
    private int maxEnergy;
    private boolean sleeping;
    private Random rn = new Random();
    private int viewDistance;
    
   public Animals(World world, Location location, Boolean isRandom, int age, int hunger, int energy) {
        super(world, location, isRandom);
        this.age = age;
        this.hunger = hunger;
        this.energy = energy;
        this.sleeping = false;
    }

    public int getAge() {
        return age;
    }

    public int getHunger() {
        return hunger;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public boolean isSleeping() {
        return sleeping;
    }

    public int getViewDistance() {
        return viewDistance;
    }

    public void aging() {
        age++;
    }

    public void hungerGrows() {
        hunger++;
    }

    public void sleep() {
        sleeping = true;
    }

    public void animalDie(World world) {
        world.removeActor(this);
    }


    private void moveRandomly(World world) {
        Location current = world.getLocation(this);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
        available.add(current);

            world.move(this, available.get(this.rn.nextInt(available.size())));
        }
}   