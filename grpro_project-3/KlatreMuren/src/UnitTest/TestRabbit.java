package UnitTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

import itumulator.actors.terrainObjects.Grass;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.world.Location;
import itumulator.world.World;



class TestRabbit {

    @Test
    void rabbitEatsGrassAndGainsEnergy() {
        World world = new World(2);

        Location rabbitLocation = new Location(0, 0);
        Rabbit rabbit = new Rabbit(world, rabbitLocation, false, 2, 1);
        int initialEnergy = rabbit.getEnergy();
        new Grass(world, rabbitLocation, false);

        world.step();
        rabbit.act(world);

        assertTrue(rabbit.getEnergy() > initialEnergy);
    }
}