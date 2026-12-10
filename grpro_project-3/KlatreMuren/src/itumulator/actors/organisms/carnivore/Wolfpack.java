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
            if (wolfLocation == null) {
                wolf.setPack(this);
                members.add(wolf);
                return;
            }
            if (world.containsNonBlocking(wolfLocation)) {
                world.delete(world.getNonBlocking(wolfLocation));
            }

            this.den = new Wolfden(world, wolfLocation, false, this);
        }
        wolf.setPack(this);
        members.add(wolf);
    }

    public void removeMember(Wolf wolf) {
        boolean removingAlpha = wolf.isAlpha();
        members.remove(wolf);
        wolf.setPack(null);
        if (removingAlpha) {
            Wolf newAlpha = getAlpha();
            if (newAlpha == null && !members.isEmpty()) {
                newAlpha = members.iterator().next();
                newAlpha.setAlpha();
            }
        }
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