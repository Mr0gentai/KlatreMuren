package itumulator.actors;

import itumulator.world.World;
import itumulator.world.Location;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public abstract class ObjectActor {
    //superklasse for alle objekter, som deler fælles egenskaber.
    protected World world;

    protected ObjectActor(World world, Location location, Boolean isRandom, boolean isNonBlocking) {
        this.world = world;
        if (isRandom) {
            if (isNonBlocking) {
                randomPlaceNonBlocking(world);
            } else {
                randomPlace(world);
            }
        } else if (location != null) {
            place(world, location, this);
        }
    }

    public void place(World world, Location location, Object object){
        //ObjectActor placeres i verden
        world.setTile(location, object);
    }

    public void randomPlace(World world){
        //ObjectActor placeres tilfældigt i verden
        Set<Location> occupiedLocations = new HashSet<>();

        for(int i = 0; i < world.getSize()*world.getSize(); i++){
            int x = new Random().nextInt(world.getSize());
            int y = new Random().nextInt(world.getSize());
            Location l = new Location(x, y);
            if (!occupiedLocations.contains(l)) {
                if (world.isTileEmpty(l)) {
                    place(world, l, this);
                    break;
                } else {
                    occupiedLocations.add(l);
                }
            
            }
        }
    }

    public void randomPlaceNonBlocking(World world){
        //Græs placeres tilfældigt i verden
        Set<Location> occupiedLocations = new HashSet<>();

        for(int i = 0; i < world.getSize()*world.getSize(); i++){
            int x = new Random().nextInt(world.getSize());
            int y = new Random().nextInt(world.getSize());
            Location l = new Location(x, y);
            if (!occupiedLocations.contains(l)) {
                if (world.containsNonBlocking(l)) {
                    occupiedLocations.add(l);
                } else {
                    place(world, l, this);
                    break;
                }
            }
        }
    }

    public void deleteTerrain(World world) {
        //Fjerner ObjectActor fra verden
        Location location = world.getLocation(this);
        if (location != null) {
            world.delete(this);
        }
    }
}