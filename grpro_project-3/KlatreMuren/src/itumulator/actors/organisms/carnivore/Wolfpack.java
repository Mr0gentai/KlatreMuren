package itumulator.actors.organisms.carnivore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Wolfpack {

private static final ArrayList<Wolfpack> wolfpacks = new ArrayList<>();

private final int number;
private final String name;
private final Set<Wolf> members;

public Wolfpack(String name) {
    this.number = wolfpacks.size() + 1;
    this.name = name + " " + number;
    this.members = new HashSet<>();
    wolfpacks.add(this);
}

public static List<Wolfpack> getWolfpacks() {
    return Collections.unmodifiableList(wolfpacks);
}

public int getNumber() {
    return number;
}

public String getName() {
    return name;
}

public Set<Wolf> getMembers() {
    return members;
}

public void addMember(Wolf wolf) {
    members.add(wolf);
}

}