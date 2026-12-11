package itumulator.actors.organisms.omnivore;

import java.awt.Color;
import java.util.Set;
import java.util.Random;

import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.carnivore.Wolf;
import itumulator.actors.terrainObjects.Berry;
import itumulator.actors.terrainObjects.Carcass;

public class Bear extends Animals {
    private boolean sleeping;
    private Location territoryCenter;
    private int territoryRadius = 3; 
    private boolean matingSeason;

    public Bear(World world, Location location, Boolean isRandom, int age, int energy) {
        super(world, location, isRandom, age, energy, 60, 4);
        this.energy = energy;
        this.sleeping = false;
        this.territoryCenter = world.getLocation(this);
        this.weight = 20 + 280 * (1 - Math.pow(Math.E, -0.6 * age));
        this.matingSeason = false;
        preyList.add(Berry.class);
        preyList.add(Wolf.class);
        preyList.add(Rabbit.class);
    }

    //breed

    public DisplayInformation getInformation() {
        if (isInfected()) {
            if (getAge() > 0) {
                if (sleeping) {
                    return new DisplayInformation(Color.gray, "bear-fungi-sleeping");
                } else {
                    return new DisplayInformation(Color.gray, "bear-fungi");
                }
            } else {
                if (sleeping) {
                    return new DisplayInformation(Color.gray, "bear-fungi-small-sleeping");
                } else {
                    return new DisplayInformation(Color.gray, "bear-fungi-small");
                }
            }
        } else {
            if (getAge() > 0) {
                if (sleeping) {
                    return new DisplayInformation(Color.black, "bear-sleeping");
                } else {
                    return new DisplayInformation(Color.black, "bear");
                }
            } else {
                if (sleeping) {
                    return new DisplayInformation(Color.black, "bear-small-sleeping");
                } else {
                    return new DisplayInformation(Color.black, "bear-small");
                }
            }
        }
    }
    // The bear's act method.
    @Override
    public void act(World world) {
        super.act(world);

        Location current = world.getLocation(this);
        for (Location tile : world.getSurroundingTiles(current)) {
            Object neighbour = world.getTile(tile);
            if (neighbour instanceof Bear) {
                Bear otherBear = (Bear) neighbour;
                if (otherBear.getAge() > 1) {

                    // 10% chance to breed

                    if (rn.nextInt(100) < 10) { 
                        for (int i = 0; i < rn.nextInt(3) + 1; i++) { // 1-2 baby bears
                        animalBreed(world);
                        }
                    }
                }
                break;
            }
        }
    }

    @Override
    protected void dayBehaviour(World world) {
        sleeping = false;
        
        //Morning or no?
        if(matingSeason) {
            morningWoodBehaviour();
        } else {
            if (energy < maxEnergy*0.75) {
                hunt(world);
            } else if(inTerritory(world)) {
                moveRandomly(world);
            } else moveTowards(world, territoryCenter);
        }
        
        
        if (energy < maxEnergy*0.75) {
            hunt(world);
        } else if(inTerritory(world)) {
            moveRandomly(world);
        } else moveTowards(world, territoryCenter);

    }

    @Override
    protected void nightBehaviour(World world) {
        if (inTerritory(world)) {
            sleeping = true;
        } else {
            moveTowards(world, territoryCenter);
        }
    }

    @Override 
    public Location animalBreed(World world) {
        Location availablespot = super.animalBreed(world);
        if (availablespot == null) {
            return null;
        }
        new Bear(world, availablespot, false, 0, energyConsumption);
        return availablespot;
    }

    public boolean isMatingSeason() {
        return matingSeason;
    }

    public void matingChance() {
        Random random = new Random();
        if (world.getCurrentTime() == 0 && random.nextInt(1,10+1) == 10) {
            matingSeason = true;
        }
    }

    private void morningWoodBehaviour() {
        int viewSave = viewDistance;
        Bear bear = null;
        for(int i= 0; i < world.getSize(); i++) {
            viewDistance = viewDistance + i;
            bear = findClosest(world, Bear.class);
            if(bear != null) {
                break;
            }
        }
        for(Location tile : world.getSurroundingTiles()) {
            if(world.getTile(tile) instanceof Bear) {
                animalBreed(world);
                viewDistance = viewSave;
                return;
            }
        }
        moveTowards(world, world.getLocation(bear));
        viewDistance = viewSave;
    }

    @Override
    public void eat(World world) {
        Location current = world.getLocation(this);

        if (eatCarcass(world, 10)) {
            return;
        }

        Object berry = world.getNonBlocking(current);
        if (berry instanceof Berry && ((Berry) berry).hasBerry()) {
            ((Berry) berry).eatBerry();
            increaseEnergy(10);
            return;
        }

        for (Location tile : world.getSurroundingTiles(current)) {
            Object nonBlocking = world.getNonBlocking(tile);
            if (nonBlocking instanceof Berry && ((Berry) nonBlocking).hasBerry()) {
                ((Berry) nonBlocking).eatBerry();
                increaseEnergy(10);
                return;
            }

            Object blocking = world.getTile(tile);
            if (blocking != null && blocking != this
                    && preyList.contains(blocking.getClass())) {
                if (kill(world)) {
                    increaseEnergy(10);
                }
                return;
            }
        }
    }

    // bear should only track grown berries, not bushes without berries.
    private void hunt(World world) {
        Location current = world.getLocation(this);
        Set<Location> range = world.getSurroundingTiles(current, viewDistance);

        Object currentFood = world.getNonBlocking(current);
        if (currentFood instanceof Berry && ((Berry) currentFood).hasBerry()) {
            eat(world);
            return;
        }

        for (Location tile : range) {
            Object carcass = world.getNonBlocking(tile);
            if (carcass instanceof Carcass) {
                moveTowards(world, tile);
                eat(world);
                return;
            }

            Object nonBlocking = world.getNonBlocking(tile);
            if (nonBlocking instanceof Berry && ((Berry) nonBlocking).hasBerry()) {
                if (distance(current, tile) <= 1) {
                    eat(world);
                } else {
                    moveTowards(world, tile);
                }
                return;
            }

            Object prey = world.getTile(tile);
            if (prey == null || !preyList.contains(prey.getClass())) {
                continue;
            }

            if (distance(current, tile) <= 1) {
                eat(world);
                return;
            }

            Location nearestEmpty = null;
            int nearestDistance = Integer.MAX_VALUE;
            for (Location adjacent : world.getEmptySurroundingTiles(tile)) {
                int adjacentDistance = distance(current, adjacent);
                if (adjacentDistance < nearestDistance) {
                    nearestEmpty = adjacent;
                    nearestDistance = adjacentDistance;
                }
            }

            if (nearestEmpty != null) {
                world.move(this, nearestEmpty);
                if (distance(world.getLocation(this), tile) == 1) {
                    eat(world);
                }
                return;
            }
        }
    }

    @Override
    protected boolean fight(World world, Object prey) {
        return rn.nextInt(100) < 70; //chancen for at dræbe
    }

    public boolean inTerritory(World world) {
        Set<Location> territory = world.getSurroundingTiles(territoryCenter, territoryRadius);
        for (Location tile : territory) {
            if (world.getLocation(this).equals(tile)) {
                return true;
            }
        }
        return false;
    }

    public Location getTerritoryCenter(){
        return territoryCenter;
    } 
    public void setTerritoryCenter(Location location){
        territoryCenter = location;
    }
}

