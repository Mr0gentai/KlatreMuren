package UnitTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import itumulator.actors.organisms.carnivore.Wolf;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.omnivore.Bear;
import itumulator.world.World;
import itumulator.world.Location;
import itumulator.actors.terrainObjects.Carcass;

class TestWolf{

    @Test
    void wolfPlace(){
        World world = new World(2);

        Location wolfLocation = new Location(0, 0);
        Wolf wolf = new Wolf(world, wolfLocation, false, 1, 100, false, null);
        
        assertTrue(world.isOnTile(wolf));
    }

    @Test
    void wolfDie(){
        World world = new World(2);

        Location wolfLocation = new Location(0, 0);
        Wolf wolf = new Wolf(world, wolfLocation, false, 1, 100, false, null);
        wolf.die(world);
        assertTrue(world.getTile(wolfLocation) instanceof Carcass);
    }

    @Test
    void wolfEat() {
        World world = new World(2);

        Location wolfLocation = new Location(0, 0);
        Wolf wolf = new Wolf(world, wolfLocation, false, 1, 10, false, null);
        
        Location foodLocation = new Location(1, 1);
        new Carcass(world, foodLocation, false, 40);
         
        wolf.eat(world);

        assertTrue(wolf.getEnergy() > 10);
    }
}