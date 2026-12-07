package itumulator.actors.organisms.omnivore;

import java.awt.Color;
import java.util.Random;

import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class Bear extends Animals {
    private boolean sleeping;
    private Random random = new Random();
    private Location territoryCenter;
    private final int territoryRadius = 5; // The radius of the bear's territory

    public Bear(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy);
        this.energy = energy;
        this.maxEnergy = 100;
        this.sleeping = false;
        this.territoryCenter = location;
    }

    // If the bear doesn't have a territory center yet, set it to the current location.
    public void initializeTerritory(World world) {
        if (this.territoryCenter == null) {
        this.territoryCenter = world.getLocation(this);
        }
    }

    /*Uses large and small bear images depending on age.
    If the bear is older than 0, it uses the large image, otherwise it uses the small image. */
    public DisplayInformation getInformation() {
        if (getAge() > 0) {
            return new DisplayInformation(Color.black, "bear-large.png");
        } else {
            return new DisplayInformation(Color.black, "bear-small.png");
        }
    }
    // The bear's act method.
    @Override
    public void act(World world) {
        // Aging and hunger logic similar to Rabbit class
        if (world.getCurrentTime() == 0) {
            aging();
        }
    }

    @Override
    public void eat() {
        // Implement eating logic for the bear
    }

    public void hunt() {
        // Implement hunting logic for the bear
    }
}

