package itumulator.actors.organisms.carnivore;
import itumulator.actors.terrainObjects.Wolfden;
import itumulator.world.World;
import java.util.HashSet;
import java.util.Set;

public class Wolfpack {
    private final Set<Wolf> members;
    private Wolfden den;
    private World world;

    public Wolfpack(World world) {
        this.members = new HashSet<>();
        this.world = world;
        Wolfpacks.register(this);
}

    public Set<Wolf> getMembers() {
        return members;
    }

    public void addMember(Wolf wolf) {
        if (getMembers().size() == 0) {
            wolf.setAlpha();
            this.den = new Wolfden(world, world.getLocation(wolf), false, this);
        }
     members.add(wolf);
    }
    
    public Wolfden getDen() {
        return den;

    }
}