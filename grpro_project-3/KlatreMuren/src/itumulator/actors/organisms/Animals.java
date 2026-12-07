import java.util.List;

public abstract class Animals extends abstractOrganism implements Actor, DynamicDisplayInformationProvider {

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