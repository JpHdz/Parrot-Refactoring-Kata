package parrot;

public class NorwegianBlueParrot extends Parrot {
    private static final double MAX_SPEED = 24.0;
    private final double voltage;
    private final boolean isNailed;
    
    public NorwegianBlueParrot(double voltage, boolean isNailed) {
        this.voltage = voltage;
        this.isNailed = isNailed;
    }
    
    @Override
    public double getSpeed() {
        return isNailed ? 0 : getBaseSpeed(voltage);
    }
    
    @Override
    public String getCry() {
        return voltage > 0 ? "Bzzzzzz" : "...";
    }

    private double getBaseSpeed(double voltage) {
        return Math.min(MAX_SPEED, voltage * super.getBaseSpeed());
    }
}
