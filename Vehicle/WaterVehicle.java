package Vehicle;

import exceptions.InvalidOperationException;

public abstract class WaterVehicle extends Vehicle{
    private boolean hasSail;

    public WaterVehicle(String id, String model, double maxSpeed, double currentMileage,boolean hasSail) {
        
        super(id,model,maxSpeed,currentMileage);
        this.hasSail = hasSail;
    }

    @Override 
    public double estimateJourneyTime(double dis) throws InvalidOperationException {

        if (dis <= 0) {
            throw new InvalidOperationException("the distance cannot be negative(T_T).");
        }
        double basetime = dis / getmaxspeed();

        basetime = basetime * 1.15;
        return basetime;
    }

    public boolean hasSail() {
        return hasSail;
    }

    public abstract String toString();
}
