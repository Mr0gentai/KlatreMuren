package itumulator.actors.terrainObjects;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.world.Location;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.actors.ObjectActor;
import itumulator.actors.organisms.carnivore.Wolfpack;
import java.awt.Color;

public class Wolfden extends ObjectActor implements NonBlocking, DynamicDisplayInformationProvider {
    Wolfpack ownerPack;

    protected World world;

    public Wolfden(World world, Location location, Boolean isRandom, Wolfpack ownerPack) {
        super(world, location, isRandom, true);
        this.ownerPack = ownerPack;
        this.world = world;
    }

    @Override
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.blue, "hole");
    }

    public void addInhabitant(Object inhabitant) {
        // Add the inhabitant to the list of inhabitants
    }

    protected void removeDen() {
        world.delete(world.getLocation(this));
    }
}