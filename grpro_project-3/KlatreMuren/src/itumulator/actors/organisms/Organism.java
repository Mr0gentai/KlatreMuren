package itumulator.actors.organisms;

import itumulator.actors.ObjectActor;
import itumulator.world.World;

public abstract class Organism extends ObjectActor {
    protected World world;
    protected int age;
    protected int energy;
    protected int maxEnergy;
    //nutrition stat based on the type of organism (herbivore, carnivore, omnivore, etc.)

    public Organism(World world, int energy, int maxEnergy) {
        this.world = world;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.age = 0;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void die() {
        // Dies if energy is 0 or less
        if (energy <= 0) {
            // Removes the organism from the world
            world.removeOrganism(this);
        }
    }

    public void eat() {
        // Checks whether the organism's energy is less than its maximum energy
        if (getEnergy() <= getMaxEnergy()*0.75) {
            // Make it search for fitting food in the world and consume it.
        }
        // Increase energy based on the food consumed
        energy += 10;
    }
}


