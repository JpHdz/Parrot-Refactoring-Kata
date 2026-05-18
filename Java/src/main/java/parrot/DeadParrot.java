package parrot;

public class DeadParrot extends Parrot {
    
    @Override
    public double getSpeed() {
        return 0.0;
    }
    
    @Override
    public String getCry() {
        return "...";
    }
}
