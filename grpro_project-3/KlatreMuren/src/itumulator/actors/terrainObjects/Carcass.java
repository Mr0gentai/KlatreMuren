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
    } else {
        int carcassWeight = (int) Math.round(weight); // rounding to make weight into and int counter that is used to se how much is left due to eating or decomposing
        this.bitesLeft = carcassWeight / 10 +1; // timer for when it should remove itself
    }
    this.setTimer = 0;
    this.timer = (int) Math.round(weight)/3 + 1; // En timer på svampens levetid alt efter ådslets vægt, hvis carcass er infeceret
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
        //Decaying over time, and it doubles up if the carcass is infected. "bitesLeft" er basically hitpoints for carcass før den fjerner sig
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
            // if the carcass is infected it leaves at new fungi when disapearing, sat til timer som er regnet udfra vægt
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
    // funktion dyr kan kalde på for at fjerne 1 "HP" fra carcass
    public void Takebite() {
        if (bitesLeft > 0) {
            bitesLeft--;
        }
    }
    // funktion der bruges til at inficere ådsler
    public void setInfected(boolean infected) {
        this.infected = infected;
    }

    public boolean isInfected() {
        return infected;
    }
}