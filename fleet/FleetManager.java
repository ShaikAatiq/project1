package fleet;

import java.security.InvalidParameterException;
import java.util.*;

import Interfaces.CargoCarrier;
import Interfaces.Maintainable;
import Interfaces.PassengerCarrier;
import Interfaces.fuelConsumable;
import Vehicle.*;
import exceptions.InsufficientFuelException;
import exceptions.InvalidOperationException;
import exceptions.OverloadException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class FleetManager  {
    private List<Vehicle> fleet_list = new ArrayList<>();
    // Track maintenance history: vehicleId -> list of records
    private Map<String, List<maintenancerecord>> logs = new HashMap<>();
    private static final double maintenance_interval = 10000.0;

    public void addVehicle(Vehicle v) throws InvalidOperationException {
        for (Vehicle existingVehicle : fleet_list) {
            if (existingVehicle.getId().equals(v.getId())) {
                throw new InvalidOperationException("Cannot add vehicle. ID '" + v.getId() + "' already exists.");
            }
        }

        fleet_list.add(v);
        System.out.println("your vehicle is added with ID: " + v.getId());
    }

    public void removeVehicle(String id) throws InvalidOperationException {
        Iterator<Vehicle> iterator = fleet_list.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            Vehicle temp_veh = iterator.next();
            if (temp_veh.getId().equals(id)) {

                iterator.remove();
                System.out.println("Vehicle with ID '" + id + "' has been removed.");
                found = true;

                break;
            }
        }

        if (!found) {
            throw new InvalidOperationException("Cannot remove vehicle. ID '" + id + "' not found.");
        }
    }

    public void startAllJourneys(double distance) {


        for(Vehicle temp_veh : fleet_list) {
            try {
                temp_veh.move(distance);
            }catch (Exception e){
                System.err.println("couldn't start vehicle Id: " + temp_veh.getId() + " error: "+ e.getMessage());
            }
        }
    }

    public void refulling_all(double amount) throws InvalidOperationException {
        if(amount < 0) {
            throw new InvalidOperationException("sry (T_T) amount cannot be less than zero.");
        }
        else {

            int vehiclesRefueled = 0;

            for (Vehicle vehicle : fleet_list) {
                if (vehicle instanceof fuelConsumable) {
                    try {

                        ((fuelConsumable) vehicle).reFuel(amount);
                        System.out.println("- Successfully refueled vehicle ID: " + vehicle.getId());
                        vehiclesRefueled++;

                    } catch (InvalidOperationException e) {
                        System.err.println("(T_T) sry Could not refuel vehicle ID '" + vehicle.getId() + "'. Reason: " + e.getMessage());
                    }
                }
            }

            if (vehiclesRefueled == 0) {
                System.out.println("sry (T_T) No vehicles in the fleet were able to be refueled.");
            } else {
                System.out.println("Refueling process complete. " + vehiclesRefueled + " vehicles were refueled.");
            }
        }
    }
    
    public double getTotalFuelConsumption(double distance) throws InsufficientFuelException {

        double consumed_fuel = 0.0;
        for(Vehicle temp_veh : fleet_list) {
            if (temp_veh instanceof fuelConsumable) {
                double temp = ((fuelConsumable) temp_veh).consumeFuel(distance);
                consumed_fuel += temp;
            }
        }
        return consumed_fuel;
    }

    public void maintainAll() {


        for(Vehicle temp_veh: fleet_list){
            //for car
            if(temp_veh instanceof Car ) {
                Car c = (Car) temp_veh;
                if (c.needsMaintenance()) {
                    c.performMaintenance();
                };
            }
            //for truck
            if(temp_veh instanceof Truck ) {
                Truck t1 = (Truck) temp_veh;
                if (t1.needsMaintenance()) {
                    t1.performMaintenance();
                };
            }
            //for bus
            if(temp_veh instanceof Bus) {
                Bus b1 = (Bus) temp_veh;
                if (b1.needsMaintenance()) {
                    b1.performMaintenance();
                }
            }
            //for airplane
            if(temp_veh instanceof Airplane) {
                Airplane a1 = (Airplane) temp_veh;
                if(a1.needsMaintenance()) {
                    a1.performMaintenance();
                }
            }
            //for cargoship
            if(temp_veh instanceof CargoShip) {
                CargoShip cargo = (CargoShip) temp_veh;
                if (cargo.needsMaintenance()) {
                    cargo.performMaintenance();
                }

            }
        }
        System.out.println("All vehicles have been maintained successfully.");;
    }

     public List<Vehicle> searchByType(String typeName) {
         List<Vehicle> results = new ArrayList<>();
         String searchType = typeName.toLowerCase();

         for (Vehicle vehicle : fleet_list) {

             String vehicleType = vehicle.getClass().getSimpleName().toLowerCase();

             if (vehicleType.equals(searchType)) {
                 results.add(vehicle);
             }
         }
         return results;
     }

    public void sortFleetByEfficiency() {
        Collections.sort(fleet_list);
        System.out.println("\nFleet has been sorted by fuel efficiency (most efficient first).");
    }

    public void generateReport() {
        //print summary
        int car_count = 0;
        int truck_count = 0;
        int airplane_count = 0;
        int cargo_count = 0;
        int bus_count = 0;

        for (Vehicle temp_veh : fleet_list) {
            if (temp_veh instanceof Car) {
                System.out.println("Car ID: " + temp_veh.getId());
                System.out.println("Car model:" + temp_veh.getmodel());
                System.out.println("fuel level: " + ((Car) temp_veh).getFuelLevel());
                System.out.println("maintenance status: " + ((Car) temp_veh).needsMaintenance());
                System.out.println("total mileage: " + temp_veh.getCurrentMileage());
                System.out.println("average efficiency: " + temp_veh.calculateFuelEfficiency());
                System.out.println("---------");
                car_count++;
            }
            if (temp_veh instanceof Truck) {
                System.out.println("Truck ID: " + temp_veh.getId());
                System.out.println("Truck model:" + temp_veh.getmodel());
                System.out.println("fuel level: " + ((Truck) temp_veh).getFuelLevel());
                System.out.println("maintenance status: " + ((Truck) temp_veh).needsMaintenance());
                System.out.println("total mileage: " + temp_veh.getCurrentMileage());
                System.out.println("average efficiency: " + temp_veh.calculateFuelEfficiency());
                System.out.println("---------");
                truck_count++;
            }
            if(temp_veh instanceof Bus) {
                System.out.println("Bus ID: " + temp_veh.getId());
                System.out.println("Bus model:" + temp_veh.getmodel());
                System.out.println("fuel level: " + ((Bus) temp_veh).getFuelLevel());
                System.out.println("maintenance status: " + ((Bus) temp_veh).needsMaintenance());
                System.out.println("total mileage: " + temp_veh.getCurrentMileage());
                System.out.println("average  efficiency: " + temp_veh.calculateFuelEfficiency());
                System.out.println("---------");
                bus_count++;
            }
            if(temp_veh instanceof Airplane) {
                System.out.println("Airplane ID: " + temp_veh.getId());
                System.out.println("Airplane model:" + temp_veh.getmodel());
                System.out.println("fuel level: " + ((Airplane) temp_veh).getFuelLevel());
                System.out.println("maintenance status: " + ((Airplane) temp_veh).needsMaintenance());
                System.out.println("total mileage: " + temp_veh.getCurrentMileage());
                System.out.println("average efficiency: " + temp_veh.calculateFuelEfficiency());
                System.out.println("---------");
                airplane_count++;
            }
            if(temp_veh instanceof CargoShip) {
                System.out.println("CargoShip ID: " + temp_veh.getId());
                System.out.println("CargoShip model:" + temp_veh.getmodel());
                System.out.println("fuel level: " + ((CargoShip) temp_veh).getFuelLevel());
                System.out.println("maintenance status: " + ((CargoShip) temp_veh).needsMaintenance());
                System.out.println("total mileage: " + temp_veh.getCurrentMileage());
                System.out.println("average efficiency: " + temp_veh.calculateFuelEfficiency());
                System.out.println("---------");
                cargo_count++;
            }


        }
        System.out.println("car count :" + car_count);
        System.out.println("truck count :" + truck_count);
        System.out.println("airplane count :" + airplane_count);
        System.out.println("cargo count :" + cargo_count);
        System.out.println("bus count :" + bus_count);

    }

     public List<Vehicle> getVehiclesNeedingMaintenance(){
         List<Vehicle> needed_maintenance_list = new ArrayList<>();
         for (Vehicle temp_veh : fleet_list) {
             if (temp_veh instanceof Maintainable) {
                 boolean b = ((Maintainable) temp_veh).needsMaintenance();
                 if (b) {
                     needed_maintenance_list.add(temp_veh);
                 }
             }
         }
         return needed_maintenance_list;
     }


    private Vehicle createVehicleFromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        String type = parts[0];

        try {
            switch (type) {
                case "Car":
                    return new Car(parts[1], parts[2],
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]));

                case "Bus":
                    return new Bus(parts[1], parts[2],
                            Double.parseDouble(parts[3]),
                            Integer.parseInt(parts[4]),
                            Double.parseDouble(parts[5]));


                case "Truck":
                    return new Truck(parts[1], parts[2],
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]));

                case "Airplane":
                    return new Airplane(parts[1], parts[2],
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4]),
                            Double.parseDouble(parts[5]));

                case "CargoShip":
                    return new CargoShip(parts[1], parts[2],
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4]),
                            Boolean.parseBoolean(parts[5]));

                default:
                    System.out.println("Unknown vehicle type: " + type);
                    return null;
            }
        } catch (Exception e) {
            System.out.println("Error parsing CSV line: " + csvLine);
            return null;
        }
    }

    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Vehicle v : fleet_list) {
                writer.println(v.toCSV());  // each subclass implements its own toCSV()
            }
            System.out.println("Fleet saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving fleet: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            fleet_list.clear();
            while ((line = br.readLine()) != null) {
                Vehicle v = createVehicleFromCSV(line);
                if (v != null) {
                    fleet_list.add(v);
                }
            }
            System.out.println("Fleet loaded from " + filename);
        } catch (IOException e) {
            System.out.println("Error loading fleet: " + e.getMessage());
        }
    }


    public void simulation(double sim_dis) {
        if(sim_dis <= 0) {
            throw new InvalidParameterException("sry (T_T) the distance must be greater than 0.");

        }else{
            System.out.println("simulation has strated for this distance: " + sim_dis + " km");
            for (Vehicle temp_veh : fleet_list) {
                try{
                    double t = temp_veh.estimateJourneyTime(sim_dis);
                    double sim_fuel_use = 0.0;

                    if(temp_veh instanceof fuelConsumable) {
                        double sim_effi = temp_veh.calculateFuelEfficiency();
                        if (sim_effi > 0) {
                            sim_fuel_use = sim_dis /  sim_effi;
                        }
                    }

                    System.out.println("' " + temp_veh.getClass().getSimpleName() + " '" +
                            " id =" + temp_veh.getId() + "; model =" + temp_veh.getmodel()  +
                            " ; sim_time: " + String.format("%.2f", t) + " hrs" +
                            "; sim_fuel: " + String.format("%.2f", sim_fuel_use));

                }
                catch(Exception e){
                    System.err.println("at this vehicle id:  " + temp_veh.getId() + " (T_T)..sry the system has crashed(failed) to run the simulation due to : " + e.getMessage());
                }

            }
        }


    }

    public void load_cargo(String id, double weight) throws OverloadException, InvalidOperationException {

        Vehicle target = findVehicleById(id);

        if (!(target instanceof CargoCarrier)) {
            throw new InvalidOperationException("sry (T_T) vehicle " + id + " exists but cannot carry cargo.");
        }

        CargoCarrier carry = (CargoCarrier) target;

        if (weight <= carry.getCargoCapacity() - carry.getCurrentCargo()) {
            carry.LoadCargo(weight);
            System.out.println("Cargo loaded: " + weight + " kg into vehicle " + target.getId());
        } else {
            throw new OverloadException("sry (T_T) cargo too heavy for " + target.getId());
        }
    }

    public void unload_cargo(String id, double weight) throws InvalidOperationException, OverloadException {
        Vehicle target = findVehicleById(id);

        if (!(target instanceof CargoCarrier)) {
            throw new InvalidOperationException("sry (T_T) vehicle " + id + " exists but cannot carry cargo.");
        }

        CargoCarrier carrier = (CargoCarrier) target;

        if (weight <= carrier.getCurrentCargo()) {
            carrier.unloadCargo(weight);
            System.out.println("Cargo unloaded: " + weight + " kg from vehicle " + target.getId());
        } else {
            throw new OverloadException("sry (T_T) cannot unload more than current cargo.");
        }
    }

    public void boardPassengers(String vehicleId, int count) throws InvalidOperationException, OverloadException {
        for (Vehicle temp_veh : fleet_list) {
            if (temp_veh.getId().equals(vehicleId) && temp_veh instanceof PassengerCarrier) {
                ((PassengerCarrier) temp_veh).boardPassengers(count);
                System.out.println("boarded: " + count + " passengers into " + temp_veh.getId() + " : vehicle.");
                return;
            }
        }
        throw new InvalidOperationException("Vehicle not found or not a passenger carrier.");
    }

    public void disembarkPassengers(String vehicleId, int count) throws InvalidOperationException {
        for (Vehicle temp_veh : fleet_list) {
            if (temp_veh.getId().equals(vehicleId) && temp_veh instanceof PassengerCarrier) {
                ((PassengerCarrier) temp_veh).disembarkPassengers(count);
                System.out.println("Disembarked " + count + " passengers from " + temp_veh.getId() + " : vehicle.");
                return;
            }
        }
        throw new InvalidOperationException("Vehicle not found or not a passenger carrier.");
    }


    //maintenance tracking
    public void scheduleMaintenance(String vehicleId) throws InvalidOperationException {
        Vehicle temp_veh = findVehicleById(vehicleId);
        logs.computeIfAbsent(vehicleId, k -> new ArrayList<>())
                .add(new maintenancerecord(temp_veh.getCurrentMileage()));
        System.out.println("Maintenance scheduled for " + vehicleId);
    }

    // Check if a vehicle needs maintenance (based on mileage)
    public boolean n_maintenance(String vehicleId) throws InvalidOperationException {
        Vehicle v = findVehicleById(vehicleId);
        double mileage = v.getCurrentMileage();

        List<maintenancerecord> history = logs.get(vehicleId);
        double lastServiceMileage = (history == null || history.isEmpty())
                ? 0
                : history.get(history.size() - 1).getMileage();

        return (mileage - lastServiceMileage) >= maintenance_interval;
    }

    // Perform maintenance on all vehicles that need it
    public void performMaintenanceForAll() {
        for (Vehicle temp_veh : fleet_list) {
            try {
                if (n_maintenance(temp_veh.getId())) {
                    logs.computeIfAbsent(temp_veh.getId(), k -> new ArrayList<>()).add(new maintenancerecord(temp_veh.getCurrentMileage()));
                    System.out.println(temp_veh.getId() + " serviced at " + temp_veh.getCurrentMileage() + " km.");
                }
            } catch (InvalidOperationException e) {
                System.out.println("Error checking maintenance: " + e.getMessage());
            }
        }
    }

    public void showMaintenanceHistory(String vehicleId) throws InvalidOperationException {
        List<maintenancerecord> history = logs.get(vehicleId);
        if (history == null || history.isEmpty()) {
            throw new InvalidOperationException("No maintenance history for " + vehicleId);
        }
        System.out.println("Maintenance history for " + vehicleId + ":");
        for (maintenancerecord record : history) {
            System.out.println(record);
        }
    }

    // Helper: find vehicle by ID
    private Vehicle findVehicleById(String id) throws InvalidOperationException {
        for (Vehicle temp_veh : fleet_list) {
            if (temp_veh.getId().equals(id)) {
                return temp_veh;
            }
        }
        throw new InvalidOperationException("Vehicle " + id + " not found.");
    }

}
