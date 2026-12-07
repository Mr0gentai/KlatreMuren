//import ... if needed

public class abstractOrganism {
    protected World world;
    protected int age;
    protected int energy;
    protected int maxEnergy;

    public abstractOrganism(World world) {
        this.world = world;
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
        if (energy < maxEnergy) {
            // Increase energy based on the food consumed
        }
        // Increase energy based on the food consumed
        energy += 10;
    }
}


