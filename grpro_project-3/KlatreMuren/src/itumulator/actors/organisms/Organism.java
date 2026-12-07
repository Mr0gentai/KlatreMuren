package itumulator.actors.organisms;

import itumulator.actors.ObjectActor;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.World;
import itumulator.world.Location;

public abstract class Organism extends ObjectActor implements Actor, DynamicDisplayInformationProvider {
    protected int age;
    protected int energy;
    protected int maxEnergy;
    //nutrition stat based on the type of organism (herbivore, carnivore, omnivore, etc.)

    public Organism(World world, Location location, Boolean isRandom, int age, int energy)  {
        super(world, location, isRandom);
        this.age = age;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        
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


