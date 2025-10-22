package Vehicle;

import Interfaces.*;
import exceptions.*;


public class Truck extends LandVehicle implements fuelConsumable, CargoCarrier, Maintainable {
    private double fuelLevel;
    private double cargoCapacity;
    private double currentCargo;
    private boolean maintenanceNeeded;

    public Truck (String id, String model, double maxSpeed, double currentMileage, int numWheels) {
        super(id, model, maxSpeed, currentMileage, numWheels);
        this.fuelLevel = 0;
        this.cargoCapacity = 5000;
        this.maintenanceNeeded = false;
    }

    @Override
    public String toCSV() {
        return String.format("Truck,%s,%s,%.1f,%.1f,%.1f,%d",
                getId(), getmodel(), getmaxspeed(),
                getCurrentMileage(), fuelLevel, getnumwheels());
    }

    @Override
    public void move(double dis) throws InvalidOperationException, InsufficientFuelException {
        if(dis < 0) {
            throw new InvalidOperationException("the distannce cannot be less than zero(T_T).");
        }
        addMileage(dis); // update mileage
        double consume = consumeFuel(dis); //fuel consumed
        //copy the fuel sufficiency check
        System.out.println();
        System.out.printf("Hauling Cargo...distance : %.2f km, cargoload: %.2f, fuel consumed : %.2f L", dis, currentCargo,  consume);
    }

    public double calculateFuelEfficiency() {
        if (getCurrentCargo() > 2500) {
            return 7.2;
        }
        return 8.0;
    }



//maintenance wale
    @Override
    public void scheduleMaintenance() {
        this.maintenanceNeeded = true;
    }

    @Override
    public boolean needsMaintenance() {
        if( getCurrentCargo() > 10000) {
            return true;
        }
        return false;
    }

    @Override
    public void performMaintenance() {
        this.maintenanceNeeded = false;
        addMileage(-10000.0);
        System.out.println("this truck id : " + getId() + "is now maintained..");
    }




//fuel wale
    @Override
    public void reFuel(double amount) throws InvalidOperationException {
        if (amount > 0) {
            this.fuelLevel += amount;
        }
        else {
            throw new InvalidOperationException("the amount cannot be less than 0(T_T).");
        }
    }

    @Override
    public double getFuelLevel() {
        return fuelLevel;
    }

    @Override
    public double consumeFuel(double dis) throws InsufficientFuelException {
        double effi = calculateFuelEfficiency();

        double fuel_req = dis / effi;
        this.fuelLevel -= fuel_req;

        return fuel_req;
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
        this.currentCargo -= weight;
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


    @Override
    public String toString() {
        return "Truck id: " + getId() + " model: " + getmodel();
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }



}
