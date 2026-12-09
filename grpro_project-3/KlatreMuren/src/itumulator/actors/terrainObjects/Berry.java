package itumulator.actors.terrainObjects;

import itumulator.actors.ObjectActor;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.world.Location;

import java.awt.Color;

public class Berry extends ObjectActor implements Actor, NonBlocking, DynamicDisplayInformationProvider {

    boolean hasBerry;
    int counter;

    public Berry(World world, Location location, Boolean isRandom) {
        super(world, location, isRandom, true);
        this.hasBerry = true;
        this.counter = 0;
    }

    @Override
    public DisplayInformation getInformation() {
        if (hasBerry) {
            return new DisplayInformation(Color.red, "bush-berries");
        } else {
            return new DisplayInformation(Color.green, "bush");
        }
    }

    @Override
    public void act(World world) {
        // Implement any behavior for the berry bush if needed
        if (world.isDay()) {
            growBerries();
        }
    }

    public boolean hasBerry() {
        return hasBerry;
    }

    public void eatBerry() {
        if (hasBerry) {
            hasBerry = false;
        }
    }

    private void growBerries() {
        counter++; 
        if (counter >= 6) { // Regrow berries after 6 ticks
            hasBerry = true;
            counter = 0; 
        }
    }
}
