package itumulator.actors.organisms;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Animals extends Organism implements Actor, DynamicDisplayInformationProvider {
    protected int old;
    protected int viewDistance;
    private Random random = new Random();

    public Animals(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy);

    }

    private void moveRandomly(World world) {
        Location current = world.getLocation(this);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
        available.add(current);

            world.move(this, available.get(this.random.nextInt(available.size())));
        }
    
    public void act(World world) {
        if (world.getCurrentTime() == 0) {
            aging();
            hungerGrows();
        }


        
    }
}