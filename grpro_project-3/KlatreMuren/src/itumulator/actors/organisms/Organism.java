package itumulator.actors.organisms;

import itumulator.actors.ObjectActor;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

public abstract class Organism extends ObjectActor implements Actor, DynamicDisplayInformationProvider {
    protected int age;

    public Organism(World world, Location location, Boolean isRandom, boolean isNonBlocking, int age) {
        super(world, location, isRandom, isNonBlocking);
        this.age = age;
    }

    public void aging() {
        age++;
    }

    public int getAge() {
        return age;
    }

    protected boolean shouldDie() {
        return false;
    }
    // thing can die, if animal leave a carcass with the approiate weight.
    public void die(World world) {
        if(world.getLocation(this) != null) {
            world.delete(this);
            
            
        }
    }
    
    protected boolean isOnMap(World world) {
        return world.contains(this) && world.isOnTile(world);
    }
}
