package itumulator.actors.organisms.carnivore;
import java.util.HashSet;
import java.util.Set;

public class Wolfpack {

String name;
Set<Wolf> members;

public Wolfpack(String name) {
    this.name = name;
    members = new HashSet<Wolf>();
}

public Set<Wolf> getMembers() {
    return members;
}

public void addMember(Wolf wolf) {
    members.add(wolf);
}

}