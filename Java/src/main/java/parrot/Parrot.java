package parrot;

public abstract class Parrot {

    abstract public double getSpeed();
    
    abstract public String getCry();

    protected double getBaseSpeed() {
        return 12.0;
    }
}
