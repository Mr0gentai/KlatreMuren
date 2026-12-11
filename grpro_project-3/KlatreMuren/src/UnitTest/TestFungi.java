package UnitTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import itumulator.actors.terrainObjects.Carcass;
import itumulator.actors.terrainObjects.Fungi;
import itumulator.world.Location;
import itumulator.world.World;

class TestFungi {

    @Test
    void carcassSpawnsFungi() {

        World world = new World(2);

        Location carcassLocation = new Location(0, 0);

        Carcass carcass = new Carcass(world, carcassLocation, false, 0);
        carcass.setInfected(true);

        carcass.act(world);

        assertTrue(world.getNonBlocking(carcassLocation) instanceof Fungi);
    }

    @Test
    void fungiSpreadsToCarcass() {

        World world = new World(2);

        Location fungiLocation = new Location(0, 0);
        Location carcassLocation = new Location(1, 1);

        Carcass carcass = new Carcass(world, carcassLocation, false, 0);
        Fungi fungi = new Fungi(world, fungiLocation, false, 100);
        for (int i = 0; i < 1000 && !carcass.isInfected(); i++) {
            fungi.infect(world);
        }

        assertTrue(carcass.isInfected());
    }
}