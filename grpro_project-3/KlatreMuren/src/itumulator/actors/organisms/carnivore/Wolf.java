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
    private boolean hasPack;
    private boolean alpha;
    
    public Wolf() {
        super();
        this.old = 12;
        this.viewDistance = 3;
        this.maxEnergy = 50 - age;
        this.hasPack = false;
        this.alpha = false;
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
        engergy -= 1; // Decrease energy each tick
        // Aging and hunger logic similar to Rabbit class
        if (world.getCurrentTime() == 0) {
            aging();
        }

        if (engergy <= 0) {
            animalDie(world);
        }

        if (age > old) {
            for (int i = 0; i < rn.nextInt(age - old) + 1; i++) {
                animalDie(world);
            }
        }
        
        hungerGrows();
        
        // Wolf dies if it is older than 12 years, with a increasing random chance of dying
        if (age > old) {
            for (int i = 0; i < rn.nextInt(age - old) + 1; i++) {
                animalDie(world);
            }
        }

    }

    public boolean hasPack() {
        return hasPack;
    } 

    public void startPack(String packName) {
        if (hasPack == false) {
            for (Location tile : world.getSurroundingTiles) {
                if (tile.Contains(abstractOrganism instanceof wolf) || Wolf.hasPack() == false) {
                    Wolfpack<Wolf> wolfpack = new Wolfpack<>();
                    add(wolf).wolfpack();
                    add(this).wolfpack();
                }
                    
    public void joinPack() {

    }

    public void moveTowardsPackemember(World world) {

    }
}   
    public void hunt() {

    
    }

        