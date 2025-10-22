package Vehicle;


import exceptions.InvalidOperationException;

public abstract class Vehicle implements Comparable<Vehicle>{
    private String id;
    private String model;
    private double maxSpeed;
    private double currentMileage;

    public Vehicle(String id, String model, double maxSpeed, double currentMileage) {
        this.id = id;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.currentMileage = 0; // tracks total distance travelled
    }

    public abstract void move(double distance) throws Exception;
    public abstract double calculateFuelEfficiency();
    public abstract double estimateJourneyTime(double distance) throws InvalidOperationException;

    public void displayInfo() {
        System.out.println("---------");
        System.out.println("this is Vehicle ID: " + id);
        System.out.println("it's Model: " + model);
        System.out.println("it's Max Speed: " + maxSpeed + " km/h");
        System.out.println("it's Current Mileage: " + currentMileage + " km");
        System.out.println("---------");
    }

    public double getCurrentMileage() {
        return currentMileage;
    }

    public String getId() {
        return id;
    }

    public String getmodel() {
        return model;
    }

    public double getmaxspeed() {
        return maxSpeed;
    }

    public void addMileage(double distance) {
        this.currentMileage += distance;
    }

    public void setCurrentMileage(double currentMileage) {
        this.currentMileage = currentMileage;
    }

    public abstract String toCSV();

    @Override
    public int compareTo(Vehicle other) {
        return Double.compare(other.calculateFuelEfficiency(), this.calculateFuelEfficiency());
    }
}
