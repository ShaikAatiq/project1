package Vehicle;

import exceptions.*;

public abstract class AirVehicle extends Vehicle {
    private double maxAltitude;

    public AirVehicle(String id, String model, double maxSpeed, double currentMileage, double maxAltitude) {
        super(id, model, maxSpeed, currentMileage);
        this.maxAltitude = maxAltitude;
    }

    @Override
    public double estimateJourneyTime(double distance) throws InvalidOperationException {
        double dis = distance;
        if (dis <= 0) {
            throw new InvalidOperationException("the distance cannot be negative(T_T).");
        }
        double base_time = dis / getmaxspeed();

        base_time *= 0.95;
        return base_time;
    }

    public double getMaxAltitude() {
        return maxAltitude;
    }

    public abstract String toString();

}
