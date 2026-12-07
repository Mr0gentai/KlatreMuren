import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import itumulator.world.Location;
import itumulator.world.World;

public abstract class Animals extends Organism implements Actor, DynamicDisplayInformationProvider {

    private Random rn = new Random();

    public Animals(World world) {
        super(world, 10, 20); // Call the superclass constructor with initial energy and maximum energy
    }

    private void moveRandomly(World world) {
        Location current = world.getLocation(this);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
        available.add(current);

            world.move(this, available.get(this.rn.nextInt(available.size())));
        }
    
    public void act() {

    }
}