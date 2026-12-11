package UnitTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import itumulator.actors.terrainObjects.Carcass;
import itumulator.actors.terrainObjects.Fungi;
import itumulator.world.Location;
import itumulator.world.World;

// Udover at ådsler nedbrydes, så hjælper svampene1 til. Således kan der opstå svampe I et ådsel2. Dette kan ikke ses på selve kortet, men svampen lever I selve ådslet. Når ådslet er nedbrudt (og forsvinder), kan den ses som en svamp placeret på kortet, der hvor ådslet lå3. For at læse inputfilerne skal du sikre dig, at et ådsel kan indlæses med svamp.
// Svampe kan kun overleve, hvis der er andre ådsler den kan sprede sig til i nærheden. Er dette ikke tilfældet, vil svampen også dø efter lidt tid. Desto større ådslet er, desto længere vil svampen leve efter ådslet er væk. Da svampen kan udsende sporer, kan den række lidt længere end kun de omkringliggende pladser.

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
        Fungi Fungi = new Fungi(world, fungiLocation, false, 100);
        carcass.act(world);

        assertTrue(world.getNonBlocking(carcassLocation) instanceof Fungi);
}
}