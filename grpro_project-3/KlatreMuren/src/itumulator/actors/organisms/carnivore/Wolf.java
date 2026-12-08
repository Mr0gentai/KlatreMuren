package itumulator.actors.organisms.carnivore;

import java.awt.Color;
import java.util.Random;

import itumulator.world.Location;
import itumulator.world.World;
import java.util.*;
import itumulator.executable.*;
import itumulator.actors.organisms.Animals;
import itumulator.actors.terrainObjects.Grass;
import itumulator.actors.terrainObjects.RabbitHole;
import itumulator.simulator.Actor;
import itumulator.world.World;

public class Wolf extends Animals {
    private int old;
    private int viewDistance;
    private int maxEnergy;
    private boolean hasPack;
    private boolean isAlpha;
    private Wolfpack pack;
    private Random rn = new Random();
    
    public Wolf(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy, 30, 6);
        this.old = 12;
        this.viewDistance = 3;
        this.maxEnergy = 50 - age;
        this.hasPack = false;
        this.isAlpha = false;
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

        energy -= 1; // Decrease energy each tick
        if (world.getCurrentTime() == 0) {
            aging();
        }

        if (energy <= 0) {
            super.die(world);
        }

        if (age > old) {
            for (int i = 0; i < rn.nextInt(age - old) + 1; i++) {
                super.die(world);
            }
        }

    }

    public boolean hasPack() {
        return hasPack;
    } 

    public void startPack(String packName) {
        if (hasPack) {
            return;
        }

        Location current = world.getLocation(this);
        for (Location tile : world.getSurroundingTiles(current)) {
            Object occupant = world.getTile(tile);
            if (occupant instanceof Wolf) {
                Wolf otherWolf = (Wolf) occupant;
                Wolfpack newPack = otherWolf.pack;
                if (newPack == null) {
                    newPack = new Wolfpack(packName);
                }

                newPack.addMember(this);
                newPack.addMember(otherWolf);
                this.pack = newPack;
                otherWolf.pack = newPack;
                this.hasPack = true;
                otherWolf.hasPack = true;
                return;
            }
        }
    }

    public void joinPack() {

    }

    public void moveTowardsPackemember(World world) {

    }

    public void hunt() {

    }
    @Override 
    public void eat(World world) {
        if (world.getSurroundingTiles().contains(Organism.class instanceof Rabbit)) {
            energy += 10;
            if (energy > maxEnergy) { 
                energy = maxEnergy;
            }
        }
    }

}
        