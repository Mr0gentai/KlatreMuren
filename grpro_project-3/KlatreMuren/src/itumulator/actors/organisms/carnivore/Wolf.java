package itumulator.actors.organisms.carnivore;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import itumulator.world.Location;
import itumulator.world.World;
import itumulator.executable.*;
import itumulator.actors.organisms.Animals;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.omnivore.Bear;
import itumulator.actors.terrainObjects.Wolfden;
import itumulator.actors.terrainObjects.Carcass;

public class Wolf extends Animals {
    private boolean hasPack;
    private Wolfpack pack;
    private boolean isAlpha;
    private Wolfden home;
    private boolean inDen;
    private boolean hasBred;
    
    public Wolf(World world, Location location, Boolean isRandom, int age, int energy, boolean forcePack, Wolfpack pack) {
        super(world, location, isRandom, age, energy, 50, 5);
        this.hasPack = false;
        this.pack = pack;
        this.isAlpha = false;
        this.hasBred = false;
        preyList.add(Rabbit.class);
        preyList.add(Bear.class);
        preyList.add(Wolf.class);
        preyList.add(Carcass.class);
        this.weight = 1+40*(1 - Math.pow(Math.E, -0.6*age));

        if (forcePack) {
            pack.addMember(this);
            this.hasPack = true;
        }
    }
    
    @Override
    public DisplayInformation getInformation() {
        if (isInfected()) {
            if (age > 0) {
                return new DisplayInformation(Color.gray, "wolf-fungi");
            } else {
                return new DisplayInformation(Color.gray, "wolf-fungi-small");
            }
        } else {
            if (age > 0) {
                return new DisplayInformation(Color.gray, "wolf");
            } else {
                return new DisplayInformation(Color.gray, "wolf-small");
            }
        }
    }

    @Override
    public void act(World world) {
        super.act(world);

        energy = energy - 2;

        if (!world.contains(this)) {
            return;
        }

        if(this.hasPack() && home == null) {
            setHome();
        }

        if (world.getCurrentTime() == 0) {
            hasBred = false;
        }
    }

    private boolean hasPack() {
        if(pack == null) {
           return false; 
        } else return true;
    }

    void setPack(Wolfpack pack) {
        this.pack = pack;
        this.hasPack = pack != null;
        if (pack == null) {
            this.isAlpha = false;
        }
    }

    void clearAlpha() {
        this.isAlpha = false;
    }
    

    public void hunt(World world) {
        Location current = world.getLocation(this);
        if (current == null) {
            return;
        }

        Set<Location> range = world.getSurroundingTiles(current, viewDistance);
        for (Location tile : range) {
            Object carcass = world.getNonBlocking(tile);
            if (carcass instanceof Carcass) {
                moveTowards(world, tile);
                eat(world);
                return;
            }

            Object prey = world.getTile(tile);
            if (prey instanceof Wolf && isPackMember((Wolf) prey)) {
                continue;
            }
            if (prey != null && preyList.contains(prey.getClass())) {
                moveTowards(world, tile);
                eat(world);
                return;
            }
        }

        moveRandomly(world);
    }

    public void eat(World world) {
        if (!isOnMap(world)) {
            return;
        }

        if (eatCarcass(world, 20)) {
            return;
        }

        Location current = world.getLocation(this);
        Set<Location> surroundingTiles = world.getSurroundingTiles(current);
        for (Location tile : surroundingTiles) {
            Object prey = world.getTile(tile);
            if (prey instanceof Wolf && isPackMember((Wolf) prey)) {
                continue;
            }
            if (prey != null && preyList.contains(prey.getClass())) {
                if (kill(world)) {
                    increaseEnergy(20);
                }
                return;
            }
        }
    }
    
    @Override
    protected boolean fight(World world, Object prey){
        int allies = 0;
        Location preyLocation = world.getLocation(prey);
        if (preyLocation == null) {
            return false;
        }

        for (Location tile : world.getSurroundingTiles(preyLocation)) {
            Object occupant = world.getTile(tile);
            if (occupant instanceof Wolf) {
                Wolf wolf = (Wolf) occupant;
                if (wolf != this && isPackMember(wolf)) {
                    allies++;
                }
            }
        }
        if (isOnMap(world) && world.getSurroundingTiles(world.getLocation(this)).contains(preyLocation)) {
            allies++;
        }

        int killChance = Math.min(50 + allies * 5, 95);
        return rn.nextInt(101) < killChance;
    }

    private void seakAlpha(World world) {
        if (!hasPack() || isAlpha || !isOnMap(world)) {
            moveRandomly(world);
            return;
        }

        Wolf alpha = pack.getAlpha();
        if (alpha == null || !alpha.isOnMap(world)) {
            moveRandomly(world);
            return;
        }

        Location current = world.getLocation(this);
        Location alphaLocation = world.getLocation(alpha);
        if (distance(current, alphaLocation) > 5) {
            moveTowards(world, alphaLocation);
            return;
        }

        Wolf target = null;
        int nearestDistance = Integer.MAX_VALUE;
        for (Wolf member : pack.getMembers()) {
            if (member == this || member == alpha) {
                continue;
            }

            Location memberLocation = world.getLocation(member);
            if (memberLocation == null) {
                continue;
            }

            int memberDistance = distance(current, memberLocation);
            if (memberDistance < nearestDistance) {
                target = member;
                nearestDistance = memberDistance;
            }
        }

        if (target == null || nearestDistance <= 1) {
            moveRandomly(world);
        } else {
            moveTowards(world, world.getLocation(target));
        }
    }

    public void formPack(World world, String packName) {
        if (hasPack()) {
            return;
        }
        Location current = world.getLocation(this);
        for (Location tile : world.getSurroundingTiles(current)) {
            Object occupant = world.getTile(tile);
            if (occupant instanceof Wolf) {
                Wolf otherWolf = (Wolf) occupant;
                
                Wolfpack newPack = otherWolf.pack;
                if (newPack == null) {
                    newPack = new Wolfpack(world);
                }
                newPack.addMember(this);
                if (!otherWolf.hasPack()) {
                    newPack.addMember(otherWolf);
                }
                return;
            }
        }
    }
    // if a pack consist of 1 member, that member will leave.
    public void leavePack() {
        if (hasPack && pack.getSize() == 1) {
            pack.removeMember(this);
        }
    }

    public boolean isPackMember(Wolf otherWolf) {
        return otherWolf != null
                && pack != null
                && pack == otherWolf.pack
                && pack.getMembers().contains(this)
                && pack.getMembers().contains(otherWolf);
    }

    // returnere true hvis der er pack member ulv nær
    public boolean checkNearbymembers(World world) {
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
    public void moveTowardsPackmember(World world) {
        if (!hasPack()) {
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
    public boolean isAlpha() {
        return isAlpha;
    }

    public void setAlpha() {
        isAlpha = true;
    }

    @Override
    public Location animalBreed(World world) {
        Location availablespot = super.animalBreed(world);
        if (availablespot == null || !hasPack()) {
            return null;
        } else {
            new Wolf(world, availablespot, false, 0, energyConsumption, true, pack);
            hasBred = true;
            return availablespot;
        }
    }
    @Override
    protected void dayBehaviour(World world) {
        if(inDen)
            outOfDen();
        if (energy < maxEnergy * 0.75){
            hunt(world);
        } else {
            seakAlpha(world);
        }

    }

    @Override
    protected void nightBehaviour(World world) {
        inDen();
        
        if (inDen && isAlpha && home != null && home.getResiding() > 1 && hasBred == false) {
            animalBreed(world);
        }
    }

    private void setHome() {
        this.home = pack.getDen();
    }

    private void inDen() {
        if(home == null || inDen) {
            return;
        }

        Location current = world.getLocation(this);
        if(current == null ) {
            return;
        }

        if(isOnMap(world)){
            current = world.getLocation(this);  
            }
        Location holeLocation = world.getLocation(home);
        if (current.equals(holeLocation)) {
            world.remove(this);
            inDen = true;
            home.addAndRemoveResiding(true);
        } else {
            moveTowards(world, holeLocation);
        }
    }

    private void outOfDen() {
    if (home == null || !inDen) {
            return;
        }
        Location denLocation = world.getLocation(home);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(denLocation));
        if (available.isEmpty()) {
            return;
        }
        world.setTile(available.get(rn.nextInt(available.size())), this);
        inDen = false;
        home.addAndRemoveResiding(false);
    }
}
        