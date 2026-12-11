package UnitTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

import itumulator.actors.organisms.carnivore.Wolf;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.omnivore.Bear;
import itumulator.actors.terrainObjects.Berry;
import itumulator.actors.terrainObjects.Carcass;
import itumulator.world.Location;
import itumulator.world.World;

class TestBear{

    @Test
    void bearEatWolf() {
        World world = new World(2);

        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 10);
        
        Location foodLocation = new Location(1, 1);
        new Wolf(world, foodLocation, false, 1, 100, false, null);
         
        bear.eat(world);

        assertTrue(bear.getEnergy() > 10);
    }

    @Test
    void bearEatRabbit() {
        World world = new World(2);

        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 10);
        
        Location foodLocation = new Location(1, 1);
        new Rabbit(world, foodLocation, false, 1, 100);
         
        bear.eat(world);

        assertTrue(bear.getEnergy() > 10);
    }

    @Test
    void bearEatBerry() {
        World world = new World(2);

        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 10);
        
        Location foodLocation = new Location(1, 1);
        new Berry(world, foodLocation, false);
         
        bear.eat(world);

        assertTrue(bear.getEnergy() > 10);
    }

    @Test
    void bearEatCarcas() {
        World world = new World(2);

        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 10);
        
        Location foodLocation = new Location(1, 1);
        new Carcass(world, foodLocation, false, 40);
         
        bear.eat(world);

        assertTrue(bear.getEnergy() > 10);
    }

    @Test
    void canBePlaced(){
        World world = new World(2);

        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 10);
        
        assertTrue(world.isOnTile(bear));
    }

    @Test
    void territoriCenter() {
        World world = new World(2);
        Location bearLocation = new Location(0, 0);
        Bear bear = new Bear(world, bearLocation, false, 2, 10);

        assertTrue(bear.getTerritoryCenter() == bearLocation);
    }
}



// Bjørnen er meget territoriel, og har som udgangspunkt ikke et bestemt sted den ’bor’. Den knytter sig derimod til et bestemt område og bevæger sig sjældent ud herfra. Dette territories centrum bestemmes ud fra bjørnens startplacering på kortet.
// Dertil spiser bjørne også bær fra buske (såsom blåbær og hindbær) når de gror i området. Bær er en god ekstra form for næring for bjørnen (om end det ikke giver samme mængde energi som når de spiser kød), men som det er med buske går der tid før bær gror tilbage.