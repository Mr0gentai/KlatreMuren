package itumulator.actors.organisms;

import itumulator.actors.ObjectActor;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Organism extends ObjectActor implements Actor, DynamicDisplayInformationProvider {
    protected int age = 1;
    protected int energy = 100;
    protected int maxEnergy = 100;

    public Organism(World world, Location location, Boolean isRandom, boolean isNonBlocking, int age, int energy) {
        super(world, location, isRandom, isNonBlocking);
        this.age = age;
        this.energy = energy;
        this.maxEnergy = energy;
    }

    public Organism(World world, Location location, Boolean isRandom, int age, int energy) {
        this(world, location, isRandom, false, age, energy);
    }

    public void aging() {
        age++;
    }

    public Organism(World world, int energy, int maxEnergy) {
        this(world, null, false, false, 0, energy);
        this.maxEnergy = maxEnergy;
    }

    public int getAge() {
        return age;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void die(World world) {
        world.delete(this);
    }

    public abstract void eat();
}
