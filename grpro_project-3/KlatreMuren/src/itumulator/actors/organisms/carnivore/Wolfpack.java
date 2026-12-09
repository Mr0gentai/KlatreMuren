package itumulator.actors.organisms.carnivore;
import java.util.HashSet;
import java.util.Set;

public class Wolfpack {

private final Set<Wolf> members;

public Wolfpack() {
    this.members = new HashSet<>();
    Wolfpacks.register(this);
}

public Set<Wolf> getMembers() {
    return members;
}

public void addMember(Wolf wolf) {
    members.add(wolf);
}

}