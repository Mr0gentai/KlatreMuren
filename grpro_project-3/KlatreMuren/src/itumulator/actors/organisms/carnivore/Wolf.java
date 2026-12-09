package itumulator.actors.organisms.carnivore;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import itumulator.world.Location;
import itumulator.world.World;
import itumulator.executable.*;
import itumulator.actors.ObjectActor;
import itumulator.actors.organisms.Animals;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.omnivore.Bear;

public class Wolf extends Animals {
    private boolean hasPack;
    private Wolfpack pack;
    private ArrayList<Class<? extends ObjectActor>> preyList;
    
    public Wolf(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, 30, 50, 5);
        this.hasPack = false;
        preyList.add(Rabbit.class);
        preyList.add(Bear.class);
        preyList.add(Wolf.class);
    }
    
    @Override
    public DisplayInformation getInformation() {
        if (age > 0) {
            return new DisplayInformation(Color.gray, "wolf-large");
        } else {
            return new DisplayInformation(Color.gray, "wolf-small");
        }
    }

    @Override
    public void act(World world) {
        super.act(world);


    }

    public boolean hasPack() {
        return hasPack;
    }

    public void hunt(World world) {
        Set<Location> range = world.getSurroundingTiles(world.getLocation(this), viewDistance);
        for (Location tile : range) {
            if (preyList.contains(world.getTile(tile))) {
                if() {
                    
                }
                world.move(this, tile);
                eat(world);
            }
        }
    }

    public void eat(World world) {
        Set<Location> surroundingTiles = world.getSurroundingTiles();
        for (Location tile : surroundingTiles) {
            if (preyList.contains(world.getTile(tile))) {
                world.delete(world.getTile(tile));
                //change for carcass later.
                this.energy = energy + 20; 
            }
        }
    }
    
    public void formPack(World world, String packName) {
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
                    newPack = new Wolfpack();
                }
                if (otherWolf.hasPack() == false) {
                newPack.addMember(this);
                newPack.addMember(otherWolf);
                this.pack = newPack;
                otherWolf.pack = newPack;
                this.hasPack = true;
                otherWolf.hasPack = true;
                return;
            }
            else {
                newPack.addMember(this);
                this.pack = newPack;
                this.hasPack = true;
                return;
            }
            }
        }
    }

    // returns true if the wolves are member of the same pack  
    public boolean isPackMember() {
        return pack != null;
    }

    // returnere true hvis der er pack member ulve nær
    public boolean checkNeabymembers(World world) {
        Location current = world.getLocation(this);
        for (Location tile : world.getSurroundingTiles(current)) {
            Object occupant = world.getTile(tile);
            if (occupant instanceof Wolf) {
                return true;
            }
        }
        return false;
    }

    // wolfes likes to stay near eachhother, uses this for their general behavior when far away
    public void moveTowardsPackemember(World world) {
        if (isPackMember() == false) {
            return;
        }

        Location current = world.getLocation(this);
        Location target = null;
        int nearestDistance = Integer.MAX_VALUE;

        for (Wolf member : pack.getMembers()) {
            if (member == this) {
                continue;
            }

            Location memberLocation = world.getLocation(member);
            if (memberLocation == null) {
                continue;
            }

            int memberDistance = distance(current, memberLocation);
            if (memberDistance < nearestDistance) {
                target = memberLocation;
                nearestDistance = memberDistance;
            }
        }

        if (target == null) {
            return;
        }

        List<Location> steps = new ArrayList<>();
        for (Location tile : world.getEmptySurroundingTiles(current)) {
            if (distance(tile, target) < nearestDistance) {
                steps.add(tile);
            }
        }

        if (!steps.isEmpty()) {
            world.move(this, steps.get(rn.nextInt(steps.size())));
        }
    }

    
    @Override 
    public void eat(World world) {
        if (energy < maxEnergy*0.75) {
            Location current = world.getLocation(this);
            for (Location tile : world.getSurroundingTiles(current)) {
                Object occupant = world.getTile(tile);
                if (occupant instanceof Rabbit) {
                    Rabbit rabbit = (Rabbit) occupant;
                    world.delete(rabbit);
                    energy += 20;
                    if (energy > maxEnergy) {
                        energy = maxEnergy;
                    }
                    return;
                }
            }
        }
    }

    @Override
    protected void dayBehaviour(World world) {
        
        throw new UnsupportedOperationException("Unimplemented method 'dayBehaviour'");
    }

    @Override
    protected void nightBehaviour(World world) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'nightBehaviour'");
    }
}
        