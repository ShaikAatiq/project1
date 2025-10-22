package Vehicle;

import Interfaces.*;
import exceptions.*;


public class Car extends LandVehicle implements Maintainable, fuelConsumable, PassengerCarrier {
    private double fuelLevel;
    private final int passengerCapacity;
    private int currentPassengers ;
    private boolean maintenanceNeeded ;

    public Car (String id, String model, double maxSpeed, double current_mileage,int numWheels) {
        super(id, model, maxSpeed, current_mileage, numWheels);
        this.fuelLevel = 0;
        this.passengerCapacity = 5;
        this.currentPassengers = 0;
        this.maintenanceNeeded = false;
    }

    @Override
    public String toCSV() {
        return String.format("Car,%s,%s,%.1f,%.1f,%d",
                getId(), getmodel(), getmaxspeed(),
                getCurrentMileage(), getnumwheels());
    }

    @Override
    public void move(double dis) throws InvalidOperationException, InsufficientFuelException {
        if(dis < 0) {
                throw new InvalidOperationException("the distance cannot be negative(T_T).");
        }
        double consumed_fuel = consumeFuel(dis);
        addMileage(dis);
        //TODO ::check fuel sufficiency
        System.out.println("yet to implement checking of fuel sufficiency.");
        System.out.printf("Driving on road... for %.2f km distance, fuel consuemed: %.2f L", dis, consumed_fuel);
    }

    public double calculateFuelEfficiency()
    {
        return 15.0;
    }

    @Override
    public String toString() {
        return  "Car id: " + getId() + " model: " + getmodel();
    }


    //passenger carrier
    @Override
    public void boardPassengers(int count) throws OverloadException {
        if(count < getPassengerCapacity() - currentPassengers){
            this.currentPassengers += count;
            System.out.println(count + " passengers boarded. current: " + currentPassengers);
        }
        else {
            throw new OverloadException("not enough space to board the passengers rn..(T_T)");
        }
    }

    @Override
    public void disembarkPassengers(int count) throws InvalidOperationException {
        if(currentPassengers == 0){
            System.out.println("no passengers left to disembark.");
        }
        if (count > currentPassengers) {
            throw new InvalidOperationException("Cannot disembark more passengers than present(T_T)");
        }

        this.currentPassengers -= count;
        System.out.println(count + " passengers removed, remaining: " + currentPassengers);
    }

    public int getPassengerCapacity()
    {
        return passengerCapacity;
    }

    public int getCurrentPassengers()
    {
        return currentPassengers;
    }




    //fuel wale
    public void reFuel(double amount) throws InvalidOperationException {
        if (amount > 0) {
            this.fuelLevel += amount;
        }
        else{
            throw new InvalidOperationException("the amount cannot be less than 0 (T_T).");
        }
    }

    public double getFuelLevel(){
        return fuelLevel;
    }

    public double consumeFuel(double dis) throws InsufficientFuelException {
        double effi = calculateFuelEfficiency();

        if (dis /effi > fuelLevel) {
            throw new InsufficientFuelException("sry can't make this journey (T_T), cuz of less fuel.");
        }
        this.fuelLevel -= dis/effi;

        return dis /effi;

    }




    //maintainable
    @Override
    public void scheduleMaintenance() {
        this.maintenanceNeeded = true;
    }

    @Override
    public boolean needsMaintenance() {
        if (getCurrentMileage() > 10000.0) {
            return true;
        }
        return false;
    }

    @Override
    public void performMaintenance() {
        this.maintenanceNeeded = false;
        addMileage(-10000.0);
        System.out.println("this Car Id : " + getId() + " is now maintenained");
    }


    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }


}
