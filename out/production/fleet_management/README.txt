*********************************************************

Welcome! This is a simple program to manage a collection (a 'fleet') 
of different vehicles. You can add cars, trucks, and airplanes, 
send them on journeys, refuel them, and much more, all through a 
simple text menu.

*********************************************************


//-----------//
// FEATURES  //
//-----------//

    »  Fleet Control
       • Add new vehicles to your fleet.
       • Remove vehicles you no longer need.
       • Save your fleet to a file and load it later.

    »  Vehicle Operations
       • Send all vehicles on a journey for a set distance.
       • Refuel your vehicles.
       • Load and unload cargo on trucks and airplanes.
       • Board and disembark passengers.

    »  Monitoring & Reports
       • Perform and track vehicle maintenance.
       • Get a full report on your fleet's status.
       • Find vehicles by type (e.g., find all 'Car's).
       • Sort your fleet by fuel efficiency.


//----------------//
// VEHICLE TYPES  //
//----------------//

The system is built to handle a variety of vehicle types, including:

    •  Land Vehicles: Car, Truck, Bus
    •  Air Vehicles: Airplane
    •  Water Vehicles: CargoShip


======================================
CLI USER GUIDE: COMMANDS & USAGE
======================================

This guide explains what each command in the application menu does.

--------------------
VEHICLE MANAGEMENT
--------------------

1.  Add Vehicle
    -   Adds a new vehicle to the fleet.
    -   You will be asked for the vehicle type (e.g., Car, Truck), ID, model, and other specific details.

2.  Remove Vehicle
    -   Removes a vehicle from the fleet.
    -   You must provide the exact ID of the vehicle to remove it.

--------------------
FLEET OPERATIONS
--------------------

3.  Start Journey
    -   Starts a journey for all vehicles in the fleet.
    -   You will be asked to enter the distance (in km) for the journey.

4.  Refuel All
    -   Adds fuel to all vehicles in the fleet that can be refueled.
    -   You must enter the amount of fuel to add.

5.  Perform Maintenance
    -   Runs the `performMaintenance` function for all vehicles that need it.

13. Route Planning
    -   Simulates a journey for a given distance to estimate travel time and fuel consumption for each vehicle. This does not change the vehicles' actual mileage or fuel.

--------------------
CARGO & PASSENGERS
--------------------

14. Loading Cargo
    -   Loads cargo onto a specific vehicle that can carry it (like a Truck).
    -   Requires the vehicle ID and the weight of the cargo to load.

15. Unloading Cargo
    -   Unloads cargo from a specific vehicle.
    -   Requires the vehicle ID and the weight of the cargo to unload.

16. Board/Disembark Passengers
    -   Opens a sub-menu to either board or remove passengers from a vehicle.
    -   You will need to provide the vehicle ID and the number of passengers.

--------------------
DATA & REPORTING
--------------------

6.  Generate Report
    -   Prints a detailed summary of every vehicle in the fleet, including its type, ID, model, fuel level, and mileage.

7.  Save Fleet
    -   Saves the current state of your entire fleet to a CSV file.
    -   You will be prompted to enter a filename.

8.  Load Fleet
    -   Clears the current fleet and loads a new one from a CSV file.
    -   You will be prompted to enter the filename to load from.

9.  Search by Type
    -   Finds and displays all vehicles of a specific type.
    -   You must enter the type to search for (e.g., "Car", "Truck").

11. Sort Fleet by Efficiency
    -   Sorts the fleet list based on each vehicle's calculated fuel efficiency, from highest to lowest.

--------------------
MAINTENANCE
--------------------

10. List Vehicles Needing Maintenance
    -   Shows a simple list of all vehicles that currently require maintenance.

17. Maintenance Tracking System
    -   Opens a sub-menu for advanced maintenance tracking.
    -   From here, you can schedule maintenance for a specific vehicle, view a vehicle's service history, or check if a specific vehicle needs service.

--------------------
SYSTEM
--------------------

12. Exit
    -   Closes the application.


//----------------//
// HOW TO RUN     //
//----------------//

Getting started is easy!

    1.  Compile: Open your computer's terminal, navigate to the 
        project folder, and run the command:
        javac main.java

    2.  Run: After it compiles, run the command:
        java main

    3.  Enjoy: A menu will appear on your screen. Just type a 
        number and press Enter to get started!