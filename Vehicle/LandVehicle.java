package Vehicle;


import exceptions.*;

abstract class LandVehicle extends Vehicle {
    private int numWheels;

    public LandVehicle(String id, String model, double maxSpeed, double currentMileage, int numWheels) {
        super(id, model, maxSpeed, currentMileage);
        this.numWheels = numWheels;
    }

    public int getnumwheels() {
        System.out.println("it has " + numWheels + " wheels");
        return numWheels;
    }

    @Override
    public double estimateJourneyTime(double distance) throws InvalidOperationException {
        double dis = distance;
        if (dis <= 0) {
            throw new InvalidOperationException("sry distance Cannot be less than 0. (T_T)");
        }

        double basetime = dis / getmaxspeed();

        basetime = basetime * 1.1;
        return basetime;
    }

    public abstract String toString();
}