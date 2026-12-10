package itumulator.actors.organisms.carnivore;
import itumulator.actors.terrainObjects.Wolfden;
import itumulator.world.World;
import itumulator.world.Location;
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

    //aura

    public int getSize() {
        return members.size();
    }

    public Set<Wolf> getMembers() {
        return members;
    }

    public void addMember(Wolf wolf) {
        if (getMembers().size() == 0) {

            wolf.setAlpha();
            Location wolfLocation = world.getLocation(wolf);

            if (world.containsNonBlocking(world.getLocation(wolf))) {

                world.remove(wolf);
                world.delete(world.getTile(wolfLocation));
                world.setTile(wolfLocation, wolf);
            }

            this.den = new Wolfden(world, wolfLocation, false, this);
        }
        members.add(wolf);
    }

    public void removeMember(Wolf wolf) {
        members.remove(wolf);
        if (members.size() == 0) {
            if (den != null) {
                den.deleteTerrain(world);
            }
            den = null;
        }
    }

    public Wolfden getDen() {
        return den;
    }

    public Wolf getAlpha() {
        for (Wolf wolf : members) {
            if (wolf.isAlpha()) {
                return wolf;
            }
        }
        return null;
    }
}