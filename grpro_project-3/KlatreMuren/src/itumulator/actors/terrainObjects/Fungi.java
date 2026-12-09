package itumulator.actors.terrainObjects;

import itumulator.actors.Animals;
import itumulator.actors.ObjectActor;
import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public class Fungi extends ObjectActor implements Actor, NonBlocking, DynamicDisplayInformationProvider {
    private double spreadRate = 0.05; // 5% chance to spread each tick
    private int spreadRadius;


    public Fungi(World world, Location location, Boolean isRandom){
        super(world, location, isRandom, true);
        this.spreadRate = 0.05; // Default spread rate
        this.infectionRate = 0.05; // Default infection rate
        this.spreadRadius = 2; // Default spread radius
    }

    @Override
    public DisplayInformation getInformation() { // the color is an RGB value for brown.
        return new DisplayInformation(new Color(139, 69, 19), "Fungi");
    }

    public void act(World world){
        if (new Random().nextDouble() < spreadRate && world.isDay()) {
            spread(world);
        }
    }
    // spreads fungi to surrounding tiles within the spread radius, replacing grass if present.
    public void spread(World world){
        Set<Location> surroundingTiles = world.getSurroundingTiles(world.getLocation(this), spreadRadius);
        Set<Location> availableTiles = new HashSet<>();
        for (Location tile : surroundingTiles) {
            Object terrain = world.getNonBlocking(tile);
            if (terrain == null || terrain instanceof Grass) {
                availableTiles.add(tile);
            }
        }

        if (availableTiles.isEmpty()) {
            return;
        }

        Location[] tiles = availableTiles.toArray(new Location[0]);
        Location target = tiles[new Random().nextInt(tiles.length)];
        Object terrain = world.getNonBlocking(target);
        if (terrain instanceof Grass) {
            world.delete(terrain);
        }
        place(world, target, new Fungi(world, null, false));
    }

    // Chance to infect animals if on the same tile and carcasses next to fungis.
    
    public void infect(World world){
        Location location = world.getLocation(this);
        Set<Location> surroundingTiles = world.getSurroundingTiles(location, 1);
        for (Location tile : surroundingTiles) {
            Object actor = world.getTile(tile);
            if (actor instanceof Animals) {
                Animals animal = (Animals) actor;
                if (new Random().nextDouble() < infectionRate) {
                    animal.setInfected(true);
                }
            }
        }
    }
}