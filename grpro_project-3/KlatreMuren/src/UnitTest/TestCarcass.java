package UnitTest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import itumulator.actors.organisms.omnivore.Bear;
import itumulator.actors.terrainObjects.Carcass;
import itumulator.world.Location;
import itumulator.world.World;


class TestCarcass {

    @Test
    void AnimalLeaveCarcass() {
        World world = new World(2);

        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 0);
        bear.die(world);

        assertTrue(world.getNonBlocking(bearLocation) instanceof Carcass);
    }



    @Test
    void LargerAnimalsLeavesBiggerCarcass() {
        World world = new World(2);

        Location lighterBearLocation = new Location(0, 0);
        Location heavierBearLocation = new Location(1, 1);

        Bear lighterBear = new Bear(world, lighterBearLocation, false, 1, 0);
        Bear heavierBear = new Bear(world, heavierBearLocation, false, 10, 0);

        lighterBear.die(world);
        heavierBear.die(world);

        assertTrue(world.getNonBlocking(lighterBearLocation) instanceof Carcass);
        assertTrue(world.getNonBlocking(heavierBearLocation) instanceof Carcass);

        Carcass lighterCarcass = (Carcass) world.getNonBlocking(lighterBearLocation);
        Carcass heavierCarcass = (Carcass) world.getNonBlocking(heavierBearLocation);

        assertTrue(heavierCarcass.getBitesLeft() > lighterCarcass.getBitesLeft());
    }

    @Test
    void CarcassDecay() {
        World world = new World(2);
        Location carcassLocation = new Location(0, 0);
        Carcass carcass = new Carcass(world, carcassLocation, false, 10);
        for (int i = 0; i < 20 ; i++) {
            carcass.act(world);
        }

        assertFalse(world.getNonBlocking(carcassLocation) instanceof Carcass);
    }
}