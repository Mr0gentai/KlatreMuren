package itumulator.actors.terrainObjects;

import itumulator.actors.ObjectActor;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.world.World;
import itumulator.executable.DisplayInformation;
import itumulator.executable.DynamicDisplayInformationProvider;
import itumulator.simulator.Actor;

import java.awt.Color;

public class Carcass extends ObjectActor implements Actor, NonBlocking, DynamicDisplayInformationProvider {

double weight;
int bitesLeft;
boolean infected;
int setTimer;
int timer;

public Carcass(World world, Location location, boolean isRandom, double weight) {
    super(world, location, isRandom, true);
    this.weight = weight;
    this.infected = false;
    if (weight <= 0) {
        this.bitesLeft = 0;
    } else if (weight < 10) {
        this.bitesLeft = 1;
    } else {
        int carcassWeight = (int) Math.round(weight);
        this.bitesLeft = carcassWeight / 10;
    }
    this.setTimer = 0;
    this.timer = (int) Math.round(weight)/3 + 1;
}

    public DisplayInformation getInformation() {
       if (weight > 10) {
        if (infected) {
            return new DisplayInformation((new Color(139, 69, 19)), "carcass-infected");
        } else {
            return new DisplayInformation(Color.red, "carcass");
        }
    }
       else {
        if (infected) {
            return new DisplayInformation((new Color(139, 69, 19)), "carcass-small-infected");
        } else {  
        return new DisplayInformation(Color.red, "carcass-small");
       }
    }
}
    @Override
    public void act(World world) {
        //Decaying over time, and it increases if the carcass is infected
        setTimer++;
        if (setTimer % 10 == 0) {
            bitesLeft--;
            if (this.isInfected() == true) {
                bitesLeft--;
            }
        }

        if (bitesLeft <= 0) {
            Location location = world.getLocation(this);
            world.delete(this);
            if (infected && location != null) {
                new Fungi(world, location, false, timer);
            }
        }
    }

    public Carcass createCarcass(World world, Location location, boolean isRandom, double weight) {
        return new Carcass(world, location, isRandom, weight);
    }

    public Carcass createCarcassFungi(World world, Location location, boolean isRandom, double weight) {
        Carcass carcass = new Carcass(world, location, isRandom, weight);
        carcass.setInfected(true);
        return carcass;
    }

    public void removeCarcass() {
        world.delete(this);
    }

    public int getBitesLeft() {
        return bitesLeft;
    }

    public void Takebite() {
        if (bitesLeft > 0) {
            bitesLeft--;
        }
    }

    public void setInfected(boolean infected) {
        this.infected = infected;
    }

    public boolean isInfected() {
        return infected;
    }
}