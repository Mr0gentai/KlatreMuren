public class Bear extends Animals {
    private int old = 20; // when the animal is considered old and have a chance to die
    private int hunger;
    private int energy;
    private int maxEnergy;
    private boolean sleeping;
    private Random rn = new Random();
    private int viewDistance;

    public Bear(World world, Location location, Boolean isRandom, int age, int hunger, int energy) {
        super(world, location, isRandom, age, hunger, energy);
        this.maxEnergy = 30;
        this.viewDistance = 5;
    }
    
    @Override
    public DisplayInformation getInformation() {
        if (getAge() > 0) {
            return new DisplayInformation(Color.black, "bear-large.png");
        } else {
            return new DisplayInformation(Color.black, "bear-small.png");
        }
    }

    @Override
    public void act(World world) {
        // Aging and hunger logic similar to Rabbit class
        if (world.getCurrentTime() == 0) {
            aging();
        }
    }

    public void hunt() {
        // Implement hunting logic for the bear
        
    }
}

