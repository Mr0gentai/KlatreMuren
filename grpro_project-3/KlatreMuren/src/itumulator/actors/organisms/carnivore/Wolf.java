package itumulator.actors.organisms.carnivore;

import java.awt.Color;
import java.util.Random;

import itumulator.world.Location;
import itumulator.world.World;
import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;

public class Wolf extends Animals {
    private int old;
    private int viewDistance;
    private int maxEnergy;
    private boolean hasPack;
    private boolean alpha;
    
    public Wolf(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy, 50, 6);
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

        engergy -= 1; // Decrease energy each tick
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
                if (tile.Contains(abstractOrganism instanceof wolf) || !hasPack()) {
                    Wolfpack<Wolf> wolfpack = new Wolfpack<>();
                    add(wolf).wolfpack();
                    add(this).wolfpack();
                }
                    
    public void joinPack() {

    }

    public void moveTowardsPackemember(World world) {

    }

    public void hunt() {

    }
}
        