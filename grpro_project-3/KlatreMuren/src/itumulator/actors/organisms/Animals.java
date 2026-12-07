public abstract class Animals extends abstractOrganism implements Actor, DynamicDisplayInformationProvider {

public Animals(World world) {
        super(world);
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