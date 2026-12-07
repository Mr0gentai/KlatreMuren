package itumulator.actors.organisms.carnivore;

import java.awt.Color;
import java.util.Random;

import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;
import itumulator.world.World;

public class Wolf extends animals implements Actor, DynamicDisplayInformationProvider {
    private int old;
    private int viewDistance;
    private int maxEnergy;
    
    public Wolf() {
        super();
        this.old = 12;
        this.viewDistance = 3;
        this.maxEnergy = 50 - age;
    }
    
    @Override
    public DisplayInformation getInformation() {
        if (age > 2) {
            return new DisplayInformation(Color.gray, "wolf-large.png");
        } else {
            return new DisplayInformation(Color.gray, "wolf-small.png");
        }
    }

    @Override
    public void act(World world) {
        // For example: hunting rabbits, moving randomly, etc.
        
        // Aging and hunger logic similar to Rabbit class
        if (world.getCurrentTime() == 0) {
            aging();
        }
        
        hungerGrows();
        
        // Wolf dies if it is older than 12 years, with a increasing random chance of dying
        if (age > old) {
            for (int i = 0; i < rn.nextInt(age - old) + 1; i++) {
                animalDie(world);
            }
        }
    }

}
