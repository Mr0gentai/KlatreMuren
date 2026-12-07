package itumulator.actors.organisms.omnivore;

import java.awt.Color;
import java.util.Random;

import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

public class Bear extends Animals {
    private int energy;
    private int maxEnergy;
    private boolean sleeping;
    private Random rn = new Random();

    public Bear(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy);

    }
    
    @Override
    public DisplayInformation getInformation() {
        if (getAge() >= 0) {
            return new DisplayInformation(Color.black, "bear-large.png");
        } else {
            return new DisplayInformation(Color.black, "bear-small.png");
        }
    }

    @Override
    public void act(World world) {
        // Aging and hunger logic similar to Rabbit class
        if (world.getCurrentTime() == 0) {
            aging();
        }
    }

    @Override
    public void eat() {

    }

    public void hunt() {
        // Implement hunting logic for the bear
        
    }
}

