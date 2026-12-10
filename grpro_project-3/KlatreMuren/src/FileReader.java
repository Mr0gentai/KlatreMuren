import itumulator.executable.Program;
import itumulator.actors.organisms.carnivore.Wolf;
import itumulator.actors.organisms.carnivore.Wolfpack;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.omnivore.Bear;
import itumulator.actors.terrainObjects.Grass;
import itumulator.actors.terrainObjects.RabbitHole;
import itumulator.actors.terrainObjects.Berry;
import itumulator.actors.terrainObjects.Carcass;
import itumulator.world.World;
import itumulator.world.Location;
//import itumulator.world.Location;

import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;


public class FileReader { 
    int display_size = 800;
    int delay = 1000;

    public void readFile(String filePath) throws FileNotFoundException {
        File file = new File(filePath);
        Scanner scanner = new Scanner(file);

        int size = scanner.nextInt();

        Program p = new Program(size, display_size, delay); 
        World world = p.getWorld();

        Random random = new Random();

        while(scanner.hasNext()) {
            String actor = scanner.next();
            int amount;
            Location bearSpawnPoint = null;

            if (scanner.hasNextInt()) {
                amount = scanner.nextInt();
                
            } else {

                String[] interval = scanner.next().split("-");
                int min = Integer.parseInt(interval[0]);
                int max = Integer.parseInt(interval[1]);

                amount = random.nextInt(min, max + 1);
                
                if(actor.equals("bear")) {   
                String[] coordinateSet = scanner.next().split(",");
                int dx = Integer.parseInt(coordinateSet[0]);
                int dy = Integer.parseInt(coordinateSet[1]);
                
                bearSpawnPoint = new Location(dx, dy);
                }
                
            }
            
             Wolfpack pack = null;
            if (actor.equals("wolf")) {
                pack = new Wolfpack(world);
            }

            for(int i = 0; i < amount; i++) {
                if(actor.equals("rabbit")) {
                    new Rabbit(world, null, true, random.nextInt(1, 9), random.nextInt(15,21));
                } else if(actor.equals("burrow")) {
                    new RabbitHole(world, null, true);
                } else if(actor.equals("grass")) {
                    new Grass(world, null, true);
                } else if(actor.equals("bear")) { 
                    if(bearSpawnPoint != null) {
                        new Bear(world, bearSpawnPoint, false, random.nextInt(1, 9), random.nextInt(15,21));
                    } else {
                        new Bear(world, null, true, random.nextInt(1, 9), random.nextInt(15,21));
                    }
                } else if (actor.equals("wolf")){
                    new Wolf(world, null, true, random.nextInt(1, 9), random.nextInt(15,21), true, pack);
                } else if (actor.equals("berry")) {
                    new Berry(world, null, true);
                } else if (actor.equals("carcass")) {
                    new Carcass(world, 1+40*(1 - Math.pow(Math.E, -0.6*random.nextInt(1,11))));
                } else if (actor.equals("carcass fungi")) {
                    new Carcass(world, 1+40*(1 - Math.pow(Math.E, -0.6*random.nextInt(1,11)))).setInfected(true);;
                }
        }
    }
        scanner.close();
        p.show();
    }
}
