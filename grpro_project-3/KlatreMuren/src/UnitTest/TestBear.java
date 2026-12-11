package UnitTest;

import org.junit.jupiter.api.Test;

import itumulator.actors.organisms.omnivore.Bear;
import itumulator.world.Location;

class TestBear{

    @Test
    void bearEatX(Object food) {
        
        Bear bear = new Bear(world, Location,true, 2, 10);
    }
    // Bjørne jager ligesom ulve, og spiser også alt.


}




// Bjørne kan placeres på kortet når input filerne beskriver dette.

// Bjørnen er meget territoriel, og har som udgangspunkt ikke et bestemt sted den ’bor’. Den knytter sig derimod til et bestemt område og bevæger sig sjældent ud herfra. Dette territories centrum bestemmes ud fra bjørnens startplacering på kortet.
// Dertil spiser bjørne også bær fra buske (såsom blåbær og hindbær) når de gror i området. Bær er en god ekstra form for næring for bjørnen (om end det ikke giver samme mængde energi som når de spiser kød), men som det er med buske går der tid før bær gror tilbage.