package itumulator.actors.terrainObjects;

import itumulator.actors.ObjectActor;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;

import java.awt.Color;
import java.util.Set;
import java.util.Random;

public class Grass extends ObjectActor implements Actor, NonBlocking, DynamicDisplayInformationProvider {
    private double spreadRate = 0.2; // 20% chance to spread each tick

    public Grass(World world, Location location, Boolean isRandom){ 
        super(world, location, isRandom, true);
    }

    @Override
    public DisplayInformation getInformation() {
        return new DisplayInformation(Color.green, "grass");
    }

    public void act(World world){
        if (new Random().nextDouble() < spreadRate && world.isDay()) {
            spread(world);
        }
    }

    public void spread(World world){
        //Græs spreder sig til nærliggende felter
        Set<Location> emptyTiles = world.getSurroundingTiles();

        for (Location l : emptyTiles) {
            if (!world.containsNonBlocking(l)) {
                place(world, l, new Grass(world, null,false));
                break;
            }
        }
    }   
}