import itumulator.executable.Program;
import itumulator.actors.organisms.carnivore.Wolf;
import itumulator.actors.organisms.carnivore.Wolfpack;
import itumulator.actors.organisms.herbivore.Rabbit;
import itumulator.actors.organisms.omnivore.Bear;
import itumulator.actors.terrainObjects.Grass;
import itumulator.actors.terrainObjects.RabbitHole;
import itumulator.actors.terrainObjects.Berry;
import itumulator.world.World;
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

            if (scanner.hasNextInt()) {
                amount = scanner.nextInt();
                
            } else {

                String[] interval = scanner.next().split("-");
                int min = Integer.parseInt(interval[0]);
                int max = Integer.parseInt(interval[1]);

                amount = random.nextInt(min, max + 1);
            }
            
             Wolfpack pack = null;
            if (actor.equals("wolf")) {
                pack = new Wolfpack(world);
            }

            for(int i = 0; i < amount; i++) {
                //Object worldObject;
 //world, availablespot, false, 0, energyConsumption, weight, true, pack
                if(actor.equals("rabbit")) {
                    new Rabbit(world, null, true, random.nextInt(1, 9), random.nextInt(15,21));
                } else if(actor.equals("burrow")) {
                    new RabbitHole(world, null, true);
                } else if(actor.equals("grass")) {
                    new Grass(world, null, true);
                } else if(actor.equals("bear")) {
                    new Bear(world, null, true, random.nextInt(1, 9), random.nextInt(15,21));
                } else if (actor.equals("wolf")){
                    new Wolf(world, null, true, random.nextInt(1, 9), random.nextInt(15,21), true, pack);
                } else if (actor.equals("berry")) {
                    new Berry(world, null, true);
                } 
                    //int x = random.nextInt(size);
                    //int y = random.nextInt(size);

                    //Location location = new Location(x, y);

                    //world.setTile(location, worldObject);
                }
            }
            scanner.close();
            p.show();
        }
    }
