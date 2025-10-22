package Vehicle;

import Interfaces.CargoCarrier;
import Interfaces.Maintainable;
import Interfaces.fuelConsumable;
import exceptions.InsufficientFuelException;
import exceptions.InvalidOperationException;
import exceptions.OverloadException;

public class CargoShip extends WaterVehicle implements CargoCarrier, Maintainable , fuelConsumable {
    private double cargocapaity;
    private double currentcargo;
    private boolean maintenanceneeded;
    private double fuellevel;



    public CargoShip(String id, String model, double maxSpeed, double currentMileage, boolean hasSail) {
        super(id, model, maxSpeed, currentMileage, hasSail);
        this.fuellevel = 0;
        this.cargocapaity = 50000;
        this.maintenanceneeded = false;

    }

    @Override
    public String toCSV() {
        return String.format("CargoShip,%s,%s,%.1f,%.1f,%b",
                getId(), getmodel(), getmaxspeed(),
                getCurrentMileage(), hasSail());
    }

    @Override
    public String toString() {
        return "CargoShip: " + getId() + " model: " + getmodel();
    }


    @Override
    public void move(double dis) throws Exception {
        if(dis < 0) {
            throw new InvalidOperationException("sry distance cannot be less than zero.(T_T)");
        }
        addMileage(dis);
        System.out.println("sailing with cargo..." + " " + currentcargo + " KG");

    }

    @Override
    public double calculateFuelEfficiency() {
        if (hasSail()) {
            return 4.0;
        }
        return 0;
    }


    @Override
    public void LoadCargo(double weight) throws OverloadException {
        if(weight < 0) {
            throw new OverloadException("weight cannot be greater than zero(T_T).");
        }
        this.currentcargo += weight;
        System.out.println("cargo capacity left : " + (cargocapaity - currentcargo));
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException {
        if(weight > currentcargo) {
            throw new InvalidOperationException("sry (T_T) throwing weight cannot be more than current.");
        }
        this.currentcargo -= weight;
        System.out.println("cargo capacity left : " + (cargocapaity - currentcargo));
    }

    @Override
    public double getCargoCapacity() {
        return cargocapaity;
    }

    @Override
    public double getCurrentCargo() {
        return currentcargo;
    }

    @Override
    public void scheduleMaintenance() {
        this.maintenanceneeded = true;
    }

    @Override
    public boolean needsMaintenance() {
        if(getCurrentCargo() > 10000) {
            return true;
        }
        else {
        return false;
        }
    }

    @Override
    public void performMaintenance() {
        this.maintenanceneeded = false;
        addMileage(-10000.0);
        System.out.println("this cargoship id : " + getId() + "is now maintained..");

    }


    @Override
    public void reFuel(double amount) throws InvalidOperationException {
        if (amount > 0) {
            this.fuellevel += amount;
        }
        else{
            throw new InvalidOperationException("the amount cannot be less than 0 (T_T).");
        }
    }

    @Override
    public double getFuelLevel() {
        return fuellevel;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException {
        double effi = calculateFuelEfficiency();

        if (distance /effi > fuellevel) {
            throw new InsufficientFuelException("sry can't make this journey (T_T), cuz of less fuel.");
        }
        this.fuellevel -= distance/effi;

        return distance /effi;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuellevel = fuelLevel;
    }


}
