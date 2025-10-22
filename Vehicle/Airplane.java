package Vehicle;

import Interfaces.*;
import exceptions.*;

public class Airplane extends AirVehicle implements fuelConsumable, PassengerCarrier, CargoCarrier, Maintainable {

    private double fuelLevel;
    private int passengerCapacity;
    private int currentpassengers;
    private double cargoCapacity;
    private double currentCargo;
    private boolean maintenanceNeeded;


    public Airplane(String id, String model, double maxSpeed, double currentMileage, double maxAltitude) {
        super(id, model, maxSpeed, currentMileage, maxAltitude);
        this.fuelLevel = 0;
        this.passengerCapacity = 200;
    }

    @Override
    public String toCSV() {
        return String.format("Airplane,%s,%s,%.1f,%.1f,%.1f",
                getId(), getmodel(), getmaxspeed(),
                getCurrentMileage(), getMaxAltitude());
    }

    @Override
    public String toString() {
        return "Airplane id: " + getId() + " model: " + getmodel();
    }

    @Override
    public void move(double dis) throws Exception {
        if (dis < 0) {
            throw new InvalidOperationException("Distance cannot be negative");
        }
        double consumed = consumeFuel(dis);
        addMileage(dis);
        System.out.println();
        System.out.printf("Flying at %.2f meters for %.2f km. Fuel consumed: %.2f L\n", getMaxAltitude(), dis, consumed);
    }

    @Override
    public double calculateFuelEfficiency() {
        return 5.0;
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




//maintenance wale
    @Override
    public void scheduleMaintenance() {
        this.maintenanceNeeded = true;
    }

    @Override
    public boolean needsMaintenance() {
        if( getCurrentMileage() > 10000) {
            maintenanceNeeded = true;
        }
        return false;
    }

    @Override
    public void performMaintenance() {
        this.maintenanceNeeded = false;

        addMileage(-10000.0);

        System.out.println("the airplane id: " + getId() + " is now maintained.");
    }




//passernger wale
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
        return passengerCapacity;
    }

    @Override
    public int getCurrentPassengers() {
        return currentpassengers;
    }




//fuel wale
    @Override
    public void reFuel(double amount) throws InvalidOperationException {
        if (amount > 0) {
            this.fuelLevel += amount;
        }
        else {
            throw new InvalidOperationException("the amount cannot be less than 0.(T_T)");
        }
    }

    @Override
    public double getFuelLevel() {
        return fuelLevel;
    }

    @Override
    public double consumeFuel(double dis) throws InsufficientFuelException {
        double effi = calculateFuelEfficiency();
        if (effi <= 0) {
            throw new InsufficientFuelException("sry fuel inssufficient rn..(T_T)");
        }
        double consumed = dis/effi;
        this.fuelLevel -= consumed;
        return consumed;

    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }




}
