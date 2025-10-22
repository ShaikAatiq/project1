package Vehicle;

import Interfaces.*;
import exceptions.*;

public class Bus extends LandVehicle implements fuelConsumable, PassengerCarrier, CargoCarrier, Maintainable {
    private double fuelLevel;
    private int passengerCapacity ;
    private int currentpassengers;
    private double cargoCapacity ;
    private double currentCargo;
    private boolean maintenanceNeeded;
    private int numwheels = 8;

    public Bus (String id, String model, double maxSpeed, int numWheels, double currentMileage ) {
        super(id, model, maxSpeed, currentMileage, numWheels);
        this.fuelLevel = 0;
        this.passengerCapacity = 50;
        this.cargoCapacity = 500;
        this.maintenanceNeeded = false;
        this.currentpassengers = 0;

    }

    @Override
    public String toCSV() {
        return String.format("Bus,%s,%s,%.1f,%d,%.1f,%.1f",
                getId(), getmodel(), getmaxspeed(),
                getnumwheels(), fuelLevel, getCurrentMileage());
    }
    @Override
    public void move(double dis) throws InvalidOperationException, InsufficientFuelException {
        if(dis < 0) {
            throw new InvalidOperationException("dis cannot be less than zero (T_T).");
        }
        addMileage(dis);
        double consumed = consumeFuel(dis);
        //same copy sufficiency check
        System.out.println("Transporting passengers and cargo...to distance: " + dis + " with cargo: " + currentCargo );
    }


    public double calculateFuelEfficiency() {
        return 10.0;
    }



//cargo wale
    @Override
    public void LoadCargo(double weight) throws OverloadException {
        if(weight < 0) {
           throw new OverloadException("weight cannot be greater than zero(T_T).");
        }
        this.currentCargo += weight;
        System.out.println("cargo capacity left : " + (cargoCapacity - currentCargo));
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException {
        if(weight > currentCargo) {
            throw new InvalidOperationException("sry (T_T) throwing weight cannot be more than current.");
        }
        currentCargo -= weight;
        System.out.println("cargo capacity left : " + (cargoCapacity - currentCargo));
    }

    @Override
    public double getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public double getCurrentCargo() {
        return currentCargo;
    }




//maintainenance wale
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
        System.out.println("the bus id: " + getId() + " is now maintained.");
    }




//passengers wale
    @Override
    public void boardPassengers(int count) throws OverloadException {
        if(count <= getPassengerCapacity() - currentpassengers) {
            this.currentpassengers += count;
            System.out.println(count + " passengers boarded. current: " + currentpassengers);
        }
        else {
            throw new OverloadException("not enough space to board the passengers rn..(T_T)");
        }
    }

    @Override
    public void disembarkPassengers(int count) throws InvalidOperationException {
        if(currentpassengers == 0){
            System.out.println("no passengers left to disembark.");
        }
        if (count > currentpassengers) {
            throw new InvalidOperationException("Cannot disembark more passengers than present(T_T)");
        }

        this.currentpassengers -= count;
        System.out.println(count + " passengers removed, remaining: " + this.currentpassengers);
    }

    @Override
    public int getPassengerCapacity() {
        return this.passengerCapacity;
    }

    @Override
    public int getCurrentPassengers() {
        return this.currentpassengers;
    }



//fuel wale
    @Override
    public void reFuel(double amount) throws InvalidOperationException {
        if (amount < 0) {
            throw new InvalidOperationException("sry amount can't be less than 0. (T_T)");
        }
        this.fuelLevel += amount;
    }

    @Override
    public double getFuelLevel() {
        return this.fuelLevel;
    }

    @Override
    public double consumeFuel(double dis) throws InsufficientFuelException {
        double effi = calculateFuelEfficiency();
        if (effi <= 0) {
            throw new InsufficientFuelException("sry fuel not enough. (T_T)");
        }
        double journey = dis /effi;
        this.fuelLevel -= journey;
        return journey;
    }


    @Override
    public String toString() {
        return "Bus id: " + getId() + " model: " + getmodel();
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }



}
