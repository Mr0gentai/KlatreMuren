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
        scanner.nextLine();

        Program p = new Program(size, display_size, delay); 
        World world = p.getWorld();

        Random random = new Random();

        while(scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("\\s+");
            String actor = parts[0].toLowerCase();
            int amountIndex = 1;

            if (parts.length > 1) {
                String secondPart = parts[1].toLowerCase();
                if (actor.equals("carcass") && secondPart.equals("fungi")) {
                    actor += " " + secondPart;
                    amountIndex = 2;
                }
            }

            int amount;
            Location bearSpawnPoint = null;
            String amountText = parts[amountIndex];

            if (amountText.matches("\\d+")) {
                amount = Integer.parseInt(amountText);
            } else {
                String[] interval = amountText.split("-");
                int min = Integer.parseInt(interval[0]);
                int max = Integer.parseInt(interval[1]);
                amount = random.nextInt(min, max + 1);
            }

            if (actor.equals("bear") && parts.length > amountIndex + 1) {
                String coordinates = parts[amountIndex + 1]
                        .replace("(", "")
                        .replace(")", "");
                String[] coordinateSet = coordinates.split(",");
                int dx = Integer.parseInt(coordinateSet[0]);
                int dy = Integer.parseInt(coordinateSet[1]);
                bearSpawnPoint = new Location(dx, dy);
            }

            Wolfpack pack = null;
            if (actor.equals("wolf")) {
                pack = new Wolfpack(world);
            }

            for (int i = 0; i < amount; i++) {
                if (actor.equals("rabbit")) {
                    new Rabbit(world, null, true, random.nextInt(1, 9), random.nextInt(15, 21));
                } else if (actor.equals("burrow")) {
                    new RabbitHole(world, null, true);
                } else if (actor.equals("grass")) {
                    new Grass(world, null, true);
                } else if (actor.equals("bear")) {
                    if (bearSpawnPoint != null && i == 0) {
                        new Bear(world, bearSpawnPoint, false, random.nextInt(1, 9), random.nextInt(15, 21));
                    } else {
                        new Bear(world, null, true, random.nextInt(1, 9), random.nextInt(15, 21));
                    }
                } else if (actor.equals("wolf")) {
                    new Wolf(world, null, true, random.nextInt(1, 9), random.nextInt(15, 21), true, pack);
                } else if (actor.equals("berry")) {
                    new Berry(world, null, true);
                } else if (actor.equals("carcass")) {
                    new Carcass(world, null, true, random.nextInt(20, 100));
                } else if (actor.equals("carcass fungi")) {
                    new Carcass(world, null, true, random.nextInt(20, 100)).setInfected(true);
                }
            }
        }
        scanner.close();
        p.show();
    }
}
