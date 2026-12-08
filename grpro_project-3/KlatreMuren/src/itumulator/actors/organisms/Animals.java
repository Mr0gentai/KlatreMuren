package itumulator.actors.organisms;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import itumulator.world.Location;
import itumulator.world.World;

public abstract class Animals extends Organism {
    private Random rn = new Random();

    protected int energy;
    protected int maxEnergy;
    protected int viewDistance;

    public Animals(World world, Location location, Boolean isRandom,int age, int energy, int maxEnergy, int viewDistance) {
        super(world, location, isRandom, false, age);
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.viewDistance = viewDistance;
    }

    private void moveRandomly(World world) {
        Location current = world.getLocation(this);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
        available.add(current);

            world.move(this, available.get(this.rn.nextInt(available.size())));
        }
    
    public void act(World world) {

        if (world.getCurrentTime() == 0) {
            aging();
        }

        if (shouldDie() == true) {
            die(world);
        } else {
            moveRandomly(world);
        }
    }
}