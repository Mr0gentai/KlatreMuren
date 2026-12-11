package UnitTest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import itumulator.actors.terrainObjects.Grass;
import itumulator.world.Location;
import itumulator.world.World;



class TestGrass {

    @Test
    void grassSpreads() {
        World world = new World(2);
        Location grassLocation = new Location(0, 0);
        Grass grass = new Grass(world, grassLocation, false);
        world.setCurrentLocation(grassLocation);

        grass.spread(world);

        boolean grassSpread = false;
        for (Location tile : world.getSurroundingTiles(grassLocation)) {
            if (world.containsNonBlocking(tile) && world.getNonBlocking(tile) instanceof Grass) {
                grassSpread = true;
                break;
            }
        }

        assertTrue(grassSpread);
    }
}
