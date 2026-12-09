package itumulator.actors.organisms.omnivore;

import java.awt.Color;
import java.util.Random;
import java.util.Set;

import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class Bear extends Animals {
    private boolean sleeping;
    private Random random = new Random();
    private Location territoryCenter;
    private int territoryRadius = 5; 

    public Bear(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy, 60, 4);
        this.energy = energy;
        this.maxEnergy = 100;
        this.sleeping = false;
        this.territoryCenter = world.getLocation(this);
    }

    //bjørne skal jage og spise 

    public DisplayInformation getInformation() {
        if (getAge() > 0) {
            if (sleeping) {
                return new DisplayInformation(Color.black, "bear-sleeping");
            } else return new DisplayInformation(Color.black, "bear");
        } else {
            if (sleeping) {
                return new DisplayInformation(Color.black, "bear-small-sleeping");
            } else return new DisplayInformation(Color.black, "bear-small");
            
        }
    }
    // The bear's act method.
    @Override
    public void act(World world) {
        super.act(world);

    }

    @Override
    protected void dayBehaviour(World world) {
    }

    @Override
    protected void nightBehaviour(World world) {
        if (inTerritory(world)) {
            sleeping = true;
        } else {
            world.move(this, territoryCenter);
        }
    }

    @Override
    public void eat(World world) {
        // Implement eating logic for the bear
    }

    public void hunt() {
        // Implement hunting logic for the bear
    }

    private boolean inTerritory(World world) {
        Set<Location> territory = world.getSurroundingTiles(territoryCenter, territoryRadius);
        for (Location tile : territory) {
            if (world.getLocation(this).equals(tile)) {
                return true;
            }
        }
        return false;
    }

    // If the bear doesn't have a territory center yet, set it to the current location.
    public void initializeTerritory(World world) {
        if (this.territoryCenter == null) {
        this.territoryCenter = world.getLocation(this);
        }
    }
}

