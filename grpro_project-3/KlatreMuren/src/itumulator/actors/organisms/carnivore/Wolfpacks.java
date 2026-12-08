package itumulator.actors.organisms.carnivore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Wolfpacks {
    private static final ArrayList<Wolfpack> wolfpacks = new ArrayList<>();

    private Wolfpacks() {
    }

    static int nextNumber() {
        return wolfpacks.size() + 1;
    }

    static void register(Wolfpack wolfpack) {
        wolfpacks.add(wolfpack);
    }

    public static List<Wolfpack> getWolfpacks() {
        return Collections.unmodifiableList(wolfpacks);
    }
}
