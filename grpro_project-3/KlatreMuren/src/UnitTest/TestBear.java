package UnitTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

import itumulator.actors.organisms.carnivore.Wolf;
import itumulator.actors.organisms.omnivore.Bear;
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
    // Bjørne jager ligesom ulve, og spiser også alt.


}




// Bjørne kan placeres på kortet når input filerne beskriver dette.

// Bjørnen er meget territoriel, og har som udgangspunkt ikke et bestemt sted den ’bor’. Den knytter sig derimod til et bestemt område og bevæger sig sjældent ud herfra. Dette territories centrum bestemmes ud fra bjørnens startplacering på kortet.
// Dertil spiser bjørne også bær fra buske (såsom blåbær og hindbær) når de gror i området. Bær er en god ekstra form for næring for bjørnen (om end det ikke giver samme mængde energi som når de spiser kød), men som det er med buske går der tid før bær gror tilbage.