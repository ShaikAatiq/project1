import java.util.*;

import Vehicle.*;
import fleet.FleetManager;
import exceptions.*;

public static void cli_int() {
    System.out.println("\nAssignment - 1");
    System.out.println("1.Add Vehicle..");
    System.out.println("2.Remove Vehicle..");
    System.out.println("3.Start Journey..");
    System.out.println("4.Refuel All..");
    System.out.println("5.Perform Maintenance..");
    System.out.println("6.Generate Report..");
    System.out.println("7.Save Fleet..");
    System.out.println("8.Load Fleet..");
    System.out.println("9.Search by Type..");
    System.out.println("10.List Vehicles needing maintenance..");
    System.out.println("11.sort fleet based on efficiency.");
    System.out.println("12.exit..");
    System.out.println("13.route planning..");
    System.out.println("14.loading cargo..");
    System.out.println("15.unloading cargo..");
    System.out.println("16.board/disembark passengers..");
    System.out.println("17.maintenance tracking system.");

}

private static void OBs(FleetManager temp_fleet) throws Exception {

    Car c1 = new Car("car1", "112200", 180, 0, 4);
    Car c2 = new Car("car2", "334455", 200, 0, 4);
    c1.reFuel(4000000);
    c1.boardPassengers(4);
    c2.reFuel(5000000);
    c2.boardPassengers(2);
    c1.move(1000);
    c2.move(10001);

    Truck t1 = new Truck("truck1", "123", 80,45,8);
    Truck t2 = new Truck("truck2", "123", 100,30,6);
    t1.move(25);
    t1.LoadCargo(1500);
    t2.move(35);
    t2.LoadCargo(2500);

    Airplane air1 = new Airplane("airplane1", "123", 800, 0,1600);
    Airplane air2 = new Airplane("airplane2", "123", 1000, 0,1600);
    air1.LoadCargo(1500);
    air2.LoadCargo(2500);
    air1.reFuel(10000);
    air2.reFuel(10000);
    air1.move(1600);
    air2.move(1600);

    temp_fleet.addVehicle(c1);
    temp_fleet.addVehicle(t1);
    temp_fleet.addVehicle(c2);
    temp_fleet.addVehicle(t2);
    temp_fleet.addVehicle(air1);
    temp_fleet.addVehicle(air2);

    c1.displayInfo();
    c2.displayInfo();
    t1.displayInfo();
    t2.displayInfo();
    air1.displayInfo();
    air2.displayInfo();

    double tot_fuel = temp_fleet.getTotalFuelConsumption(45);
    System.out.println("Total fuel consumption: " + tot_fuel);

}

public static void identify_veh_add(FleetManager fleet , Scanner in ) {
    try{
        System.out.println("enter type (Car, Truck, Bus, Airplane, CargoShip):");
        String type =  in.nextLine().toLowerCase().trim();
        System.out.println("this is type: " + type); //to remove

        System.out.println("enter Id :");
        String id = in.nextLine().toLowerCase().trim();
        System.out.println("this is id: " + id); //to remove

        System.out.println("enter Model :");
        String model = in.nextLine().toLowerCase().trim();
        System.out.println("this is model: " + model);    //to remove

        System.out.println("enter maxspeed :");
        double maxspeed = Double.parseDouble(in.nextLine());
        System.out.println("this is maxspeed: " + maxspeed);//to remove

        switch (type) {
            case "car":

                int wheels = 4;
                Car temp_c = new Car(id, model, maxspeed, 0, wheels);
                fleet.addVehicle(temp_c);

                break;

            case "bus":

                int bus_wheels = 8;
                Bus b1 = new Bus(id, model,maxspeed, 0, bus_wheels);
                fleet.addVehicle(b1);

                break;


            case "truck":

                System.out.println("enter number of wheels: ");
                int truck_wheels = in.nextInt();

                Truck temp_t = new Truck(id, model, maxspeed, 0, truck_wheels);
                fleet.addVehicle(temp_t);
                System.out.println("added vehicle...truck id :" + temp_t.getId());
                break;

            case  "airplane":
                System.out.println("enter max altitude level: ");
                double max_alt = in.nextDouble();

                Airplane air1 = new Airplane(id, model, maxspeed, 0, max_alt);
                fleet.addVehicle(air1);
                System.out.println("added vehicle...airplane id :" + air1.getId());
                break;

            case "cargoship":

                CargoShip cship1 = new CargoShip(id,model, maxspeed, 0, false);
                fleet.addVehicle(cship1);
                break;

            default:
                System.err.println("please enter a valid type (T_T)");
                break;
        }

    }
    catch(InvalidOperationException excep) {
        System.err.println("(T_T) couldn't add vehicle  : " + excep.getMessage());
    }
    catch (Exception excep) {
        System.err.println("(T_T) sorry adding failed  : " + excep.getMessage());
    }
}

public static void  main(String[] args) throws Exception {
    FleetManager new_fleet = new FleetManager();

    Scanner input = new Scanner(System.in);
    boolean con = true;

//    OBs(new_fleet);

    while (con) {
        cli_int();
        int num = input.nextInt();
        input.nextLine();

        switch (num) {
            case 1:// add vehicle
                System.out.println("adding vehicle.");
                identify_veh_add(new_fleet, input);
                break;

            case 2:// remove vehicle
                System.out.println("enter the id you want to remove" );
                String id = input.nextLine();
                new_fleet.removeVehicle(id);
                break;

            case 3://start journey
                System.out.println("Starting Journey for all...please enter distance");
                new_fleet.startAllJourneys(input.nextDouble());
                break;

            case 4://refuel all
                System.out.println("refueling all..please enter the amount");
                double amount = input.nextDouble();
                new_fleet.refulling_all(amount);
                break;

            case 5://perform maintenance
                System.out.println("maintaining all...");
                new_fleet.maintainAll();
                break;

            case 6://generate report
                System.out.println("generating report...");
                new_fleet.generateReport();
                break;

            case 7://save fleet
                System.out.print("Enter filename to save: ");
                String saveFile = input.nextLine();
                new_fleet.saveToFile(saveFile);

                break;

            case 8://load fleet
                System.out.print("Enter filename to load: ");
                String loadFile = input.nextLine();
                new_fleet.loadFromFile(loadFile);
                break;

            case 9://search by type
                System.out.print("Enter vehicle type to search for (e.g., Car, Truck): ");
                String in = input.nextLine().toLowerCase().trim();
                List<Vehicle> veh_found = new_fleet.searchByType(in);

                if (veh_found.isEmpty()) {
                    System.out.println("No vehicles of type '" + in + "' found.");}
                 else {
                    System.out.println("Found " + veh_found.size() + " vehicle(s) of type '" + in + "':");
                    for (Vehicle v : veh_found) {
                        v.displayInfo();
                    }
                }
                    break;

            case 10: // list vehicles needing maintenance

                   List l = new_fleet.getVehiclesNeedingMaintenance();
                   if (l.isEmpty()) {
                       System.out.println("no vehicles left for maintenance");
                   }
                   else {
                       System.out.println("list of vehicles needs maintenance...");
                       for (int i = 0; i < l.size(); i++) {
                           System.out.println(l.get(i));
                       }
                       break;
                   }
                break;


            case 11: // sort fleet based on efficiency
                        new_fleet.sortFleetByEfficiency();
                        System.out.println("sorted fleet by efficiency...");
                        new_fleet.generateReport();
                        break;

            case 12:// exit
                        System.out.println("exiting...");
                        con = false;
                        break;

            case 13://route planning
                System.out.println("enter the distance for the planning: ");
                double dis =  input.nextDouble();
                new_fleet.simulation(dis);
                break;

            case 14://loading cargo
                System.out.println("enter the (ID) where you want to laod. ");
                String temp_id = input.nextLine().trim().toLowerCase();

                System.out.println("enter the weight you want to load;");
                double weight = input.nextDouble();

                new_fleet.load_cargo(temp_id, weight);
                System.out.println("cargo loaded into : " + temp_id + " " +  weight + " kg");
                break;

            case 15://unloading cargo
                System.out.println("enter the (ID) where you want to unlaod. ");
                String temp_id2 = input.nextLine().trim().toLowerCase();

                System.out.println("enter the weight you want to unload;");
                double weight2 = input.nextDouble();
                new_fleet.unload_cargo(temp_id2, weight2);
                System.out.println("cargo unloaded into : " + temp_id2 + " " +  weight2 + " kg");
                break;


            case 16:
                System.out.println("1. board passenger/s , 2. disembark passenger/s");
                int temp_num = input.nextInt();
                input.nextLine();


                switch (temp_num) {
                    case 1://board passengers
                        System.out.println("enter vehicle id : ");
                        String veh_id = input.nextLine().toLowerCase().trim();

                        System.out.println("enter the number of passengers to board: ");
                        int count = input.nextInt();
                        input.nextLine();

                        new_fleet.boardPassengers(veh_id ,count);
                        break;

                    case 2://disembark passengers
                        System.out.println("enter vehicle id : ");
                        String veh_id2 = input.nextLine().toLowerCase().trim();

                        System.out.println("enter the number of passengers to disembark : ");
                        int count2 = input.nextInt();
                        input.nextLine();

                        new_fleet.disembarkPassengers(veh_id2, count2);
                        break;
                    default:
                        System.err.println("(T_T) invalid choice");
                }
                break;

            case 17://maintenance tracking ....
                System.out.println();
                System.out.println("----------MAINTENANCE TRACKING-------");
                boolean contin = true;
                while(contin) {
                    System.out.println("1. schedule maintenance for specific vehicle ,\n 2. perform maintenance,\n 3. show maintenace history \n, 4. check if vehicle needs maintenance, \n 5. go back");
                    int temp_num2 = input.nextInt();
                    input.nextLine();

                    switch (temp_num2) {
                        case 1://schedule maintenance
                            System.out.println("enter vehichle id to schedule maintenance:");
                            String sId = input.nextLine().trim().toLowerCase();
                            try {
                                new_fleet.scheduleMaintenance(sId);
                            } catch (Exception e) {
                                System.err.println("sry (T_T) " + e.getMessage());
                            }
                            break;

                        case 2:
                            System.out.println("Performing maintenance for all vehicles that need it...");
                            new_fleet.performMaintenanceForAll();
                            break;

                        case 3:
                            System.out.println("enter id to view history:");
                            String hId = input.nextLine().trim().toLowerCase();
                            try {
                                new_fleet.showMaintenanceHistory(hId);
                            } catch (Exception e) {
                                System.err.println("Error: " + e.getMessage());
                            }
                            break;

                        case 4:
                            System.out.println("enter id  to check:");
                            String nId = input.nextLine().trim().toLowerCase();
                            try {
                                boolean needed = new_fleet.n_maintenance(nId);
                                if (needed) {
                                    System.out.println("Vehicle " + nId + " needs maintenance.");
                                } else {
                                    System.out.println("Vehicle " + nId + " does not need maintenance yet.");
                                }
                            } catch (Exception e) {
                                System.err.println("Error: " + e.getMessage());
                            }
                            break;

                        default:
                            System.out.println("going back");
                            contin = false;
                            break;
                    }
                }

            default:
                        System.out.println("please enter valid option.");

        }
    }
}