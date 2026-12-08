package itumulator.actors.organisms;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import itumulator.world.Location;
import itumulator.world.World;

public abstract class Animals extends Organism {
    private Random rn = new Random();

    protected int energy;
    protected int maxEnergy;
    protected int viewDistance;

    protected int energyConsumption = 10;

    public Animals(World world, Location location, Boolean isRandom,int age, int energy, int maxEnergy, int viewDistance) {
        super(world, location, isRandom, false, age);
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.viewDistance = viewDistance;
    }

    protected void moveRandomly(World world) {
        Location current = world.getLocation(this);
        List<Location> available = new ArrayList<>(world.getEmptySurroundingTiles(current));
        available.add(current);

            world.move(this, available.get(this.rn.nextInt(available.size())));
        }
    
        @Override
        public void act(World world) {

        if(world.getCurrentTime() == 0) {
            ageingAndEnergyConsumption();
        }

        if (shouldDie()) {
            die(world);
            return;
        }
    
        if(world.isNight()) {
            nightBehaviour(world);
        } else { 
            dayBehaviour(world);
        }
    }

    protected abstract void dayBehaviour(World world);

    protected abstract void nightBehaviour(World world);

    @Override
    protected boolean shouldDie() {
        return energy <= 0;
    }

    protected void ageingAndEnergyConsumption() {
        aging();
        energy--;
    }
    
    
    public Location animalBreed(World world) {

        if (age > 1 && energy > energyConsumption) {
            energy = energy - energyConsumption; 

            Location current = world.getLocation(this);
            List<Location> emptyTiles = new ArrayList<>(world.getEmptySurroundingTiles(current));
            if (!emptyTiles.isEmpty()) {
                Location availablespot = emptyTiles.get(rn.nextInt(emptyTiles.size()));
                return availablespot;
            }
        }
        return null;
    }
    
    //world.setTile(availablespot, babyAnimal);
    //Animals babyAnimal = new Animals(world, null, false, 0, energyConsumption, maxEnergy, viewDistance);
    
    protected void increaseEnergy(int amount) {
        energy = Math.min(energy + amount, maxEnergy);
    }
    

}