package Interfaces;


import exceptions.InvalidOperationException;
import exceptions.OverloadException;

// Copy from the FuelConsumable Interface .... 
public interface CargoCarrier {
    
    void LoadCargo(double weight) throws OverloadException;
    void unloadCargo(double weight) throws InvalidOperationException;
    double getCargoCapacity() ;
    double getCurrentCargo() ;
}
