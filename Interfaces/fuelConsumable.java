package Interfaces;

import exceptions.InsufficientFuelException;
import exceptions.InvalidOperationException;

public interface fuelConsumable {

    void reFuel(double amount) throws InvalidOperationException;
    double getFuelLevel();
    double consumeFuel(double distance) throws InsufficientFuelException;
}
