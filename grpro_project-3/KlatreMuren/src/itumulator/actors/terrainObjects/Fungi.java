package itumulator.actors.terrainObjects;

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
    private double spreadRate;
    private double infectionRate;
    private int spreadRadius;
    private int expirationTimer;


    public Fungi(World world, Location location, Boolean isRandom, int expirationTimer){
        super(world, location, isRandom, true);
        this.spreadRate = 0.02; // Default spread rate
        this.infectionRate = 0.1; // Default infection rate
        this.spreadRadius = 2; // Default spread radius
        this.expirationTimer = expirationTimer;
    }

    @Override
    public DisplayInformation getInformation() { // the color is an RGB value for brown.
        return new DisplayInformation(new Color(139, 69, 19), "Fungi");
    }

    public void act(World world){
        Random random = new Random();
        if (world.isDay() && random.nextDouble() < spreadRate) {
            spread(world);
        }
        infect(world);

        if (expirationTimer == 0) {
            world.delete(this);
        }
        expirationTimer--;
    }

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

        place(world, target, new Fungi(world, null, false, 20));
    }

    public void infect(World world){
        Location location = world.getLocation(this);
        Set<Location> affectedTiles = new HashSet<>(world.getSurroundingTiles(location, 2));
        affectedTiles.add(location);
        Random random = new Random();

        for (Location tile : affectedTiles) {
            Object terrain = world.getNonBlocking(tile);
            if (terrain instanceof Carcass) {
                Carcass carcass = (Carcass) terrain;
                if (!carcass.isInfected() && random.nextDouble() < infectionRate) {
                    carcass.setInfected(true);
                }
            }
        }
    }
}