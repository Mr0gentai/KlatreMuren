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

import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.File;
import java.io.FileNotFoundException;


public class FileReader { 
    private static final Pattern LOCATION_PATTERN = Pattern.compile("\\((\\d+),(\\d+)\\)");
    int display_size = 800;
    int delay = 1000;

    public void readFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }

        Scanner scanner;
        try {
            scanner = new Scanner(file);
        } catch (FileNotFoundException e) {
            return;
        }
        int size = scanner.nextInt();
        scanner.nextLine();

        Program p = new Program(size, display_size, delay);
        World world = p.getWorld();
        Random random = new Random();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

                String[] parts = line.split("\\s+");
                if (parts.length < 2) {
                    continue;
                }

                String actor = parts[0].toLowerCase();
                int amountIndex = 1;

                if (actor.equals("carcass") && parts.length > 2
                        && parts[1].equalsIgnoreCase("fungi")) {
                    actor += " fungi";
                    amountIndex = 2;
                } else if (actor.equals("cordyceps") && parts.length > 2) {
                    actor = "cordyceps " + parts[1].toLowerCase();
                    amountIndex = 2;
                }

                if (parts.length <= amountIndex) {
                    continue;
                }

                int amount;
                String amountText = parts[amountIndex];
                if (amountText.matches("\\d+")) {
                    amount = Integer.parseInt(amountText);
                } else if (amountText.matches("\\d+-\\d+")) {
                    String[] interval = amountText.split("-");
                    if (interval.length != 2) {
                        continue;
                    }

                    int min = Integer.parseInt(interval[0]);
                    int max = Integer.parseInt(interval[1]);
                    if (min > max) {
                        continue;
                    }
                    amount = random.nextInt(min, max + 1);
                } else {
                    continue;
                }

                Location bearLocation = null;
                if (actor.equals("bear") && parts.length > amountIndex + 1) {
                    Matcher locationMatcher = LOCATION_PATTERN.matcher(parts[amountIndex + 1]);
                    if (!locationMatcher.matches()) {
                        throw new IllegalArgumentException("Invalid bear location: "
                                + parts[amountIndex + 1]);
                    }
                    bearLocation = new Location(
                            Integer.parseInt(locationMatcher.group(1)),
                            Integer.parseInt(locationMatcher.group(2)));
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
                        Location location = i == 0 ? bearLocation : null;
                        new Bear(world, location, location == null,
                                random.nextInt(1, 9), random.nextInt(15, 21));
                    } else if (actor.equals("wolf")) {
                        new Wolf(world, null, true, random.nextInt(1, 9), random.nextInt(15, 21), true, pack);
                    } else if (actor.equals("berry")) {
                        new Berry(world, null, true);
                    } else if (actor.equals("carcass")) {
                        new Carcass(world, null, true, random.nextInt(20, 100));
                    } else if (actor.equals("carcass fungi")) {
                        new Carcass(world, null, true, random.nextInt(20, 100)).setInfected(true);
                    } else {
                        continue;
                    }
                }
        }
        scanner.close();
        p.show();
    }
}
