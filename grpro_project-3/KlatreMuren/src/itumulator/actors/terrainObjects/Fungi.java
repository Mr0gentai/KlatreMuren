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
    private double infectionRate;
    private int expirationTimer;
    private int sporeRadius;
    private int timeWithoutCarcass;


    public Fungi(World world, Location location, Boolean isRandom, int expirationTimer){
        super(world, location, isRandom, true);
        this.infectionRate = 0.1; // Default infection rate every tick
        this.expirationTimer = expirationTimer;
        this.sporeRadius = 3;
        this.timeWithoutCarcass = 0;
    }

    @Override
    public DisplayInformation getInformation() { // the color is an RGB value for brown.
        return new DisplayInformation(new Color(139, 69, 19), "Fungi");
    }
    // act bruger infect og fjerner sig selv når expirationTimer rammer 0. expiration timer er sat af carcass og dermed dyrets vægt.
    public void act(World world){
        Location location = world.getLocation(this);
        if (location == null) {
            return;
        }

        if (hasCarcassToInfect(world, location)) {
            timeWithoutCarcass = 0;
        } else {
            timeWithoutCarcass++;
        }

        infect(world);

        if (expirationTimer <= 0 || timeWithoutCarcass >= 3) {
            world.delete(this);
        }
        expirationTimer--;
    }

    private boolean hasCarcassToInfect(World world, Location location) {
        Set<Location> nearbyTiles = new HashSet<>(world.getSurroundingTiles(location, sporeRadius));
        nearbyTiles.add(location);

        for (Location tile : nearbyTiles) {
            Object terrain = world.getNonBlocking(tile);
            if (terrain instanceof Carcass && !((Carcass) terrain).isInfected()) {
                return true;
            }
        }
        return false;
    }
    // Swamp infect carcass i et større areal rundt om sig
    public void infect(World world){
        Location location = world.getLocation(this);
        if (location == null) {
            return;
        }
        Set<Location> affectedTiles = new HashSet<>(world.getSurroundingTiles(location, sporeRadius));
        affectedTiles.add(location);
        Random random = new Random();

        for (Location tile : affectedTiles) {
            Object terrain = world.getNonBlocking(tile);
            if (terrain instanceof Carcass) {
                Carcass carcass = (Carcass) terrain;
                if (carcass.isInfected() == false && random.nextDouble() < infectionRate) {
                    carcass.setInfected(true);
                }
            }
        }
    }
}