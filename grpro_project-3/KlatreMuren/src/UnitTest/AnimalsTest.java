package UnitTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;

import org.junit.jupiter.api.Test;

import itumulator.actors.organisms.Animals;
import itumulator.executable.DisplayInformation;
import itumulator.world.Location;
import itumulator.world.World;

class AnimalsTest {
    @Test
    void newAnimalIsNotInfected() {
        Animals animal = new TestAnimal(new World(3), 8, 10);

        assertFalse(animal.isInfected());
    }

    @Test
    void infectionCanBeTurnedOnAndOff() {
        Animals animal = new TestAnimal(new World(3), 8, 10);

        animal.setInfected(true);
        assertTrue(animal.isInfected());

        animal.setInfected(false);
        assertFalse(animal.isInfected());
    }

    @Test
    void addingEnergyDoesNotExceedMaximum() {
        TestAnimal animal = new TestAnimal(new World(3), 8, 10);

        animal.addEnergy(5);

        assertEquals(10, animal.energy());
    }

    private static class TestAnimal extends Animals {
        TestAnimal(World world, int energy, int maxEnergy) {
            super(world, new Location(1, 1), false, 0, energy, maxEnergy, 1);
        }

        void addEnergy(int amount) {
            increaseEnergy(amount);
        }

        int energy() {
            return energy;
        }

        @Override
        public DisplayInformation getInformation() {
            return new DisplayInformation(Color.gray, "test-animal");
        }

        @Override
        protected void eat(World world) {
        }

        @Override
        protected void dayBehaviour(World world) {
        }

        @Override
        protected void nightBehaviour(World world) {
        }
    }
}
