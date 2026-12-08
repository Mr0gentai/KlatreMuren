package itumulator.actors.organisms.carnivore;
import java.util.HashSet;
import java.util.Set;

public class Wolfpack {

private final int number;
private final String name;
private final Set<Wolf> members;

public Wolfpack(String name) {
    this.number = Wolfpacks.nextNumber();
    this.name = name + " " + number;
    this.members = new HashSet<>();
    Wolfpacks.register(this);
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