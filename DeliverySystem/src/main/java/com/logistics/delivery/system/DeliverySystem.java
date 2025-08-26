/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.logistics.delivery.system;

/**
 *
 * @author LapMaster
 */


import com.logistics.delivery.datastructures.*;
import com.logistics.delivery.model.*;

import java.util.*;
import java.util.Scanner;

//This is the main class to manage delivery process
public class DeliverySystem {
    private final MaxPriorityParcelHeap parcelHeap = new MaxPriorityParcelHeap(); //manage parcel requests
    private final VehicleManageHashTable vehicleHash = new VehicleManageHashTable(); // hash table for manage vehicle
    private final CityMapGraph cityMap = new CityMapGraph(); //city map for routing

    
    // add a parcel request to the system
    public void addParcel(Parcel parcel) {
        parcelHeap.add(parcel);
    }

    //add a vehicle 
    public void addVehicle(Vehicle vehicle) {
        vehicleHash.addVehicle(vehicle); 
    }

    // add a delivery zone to the city map
    public void addZone(String zone) {
        cityMap.addZone(zone);
    }

    //add a road between two zones
    public void addRoad(String source, String destination, int weight) {
        cityMap.addRoad(source, destination, weight);
    }

    
    
    
    //assigns parcels to vehicles and prints the delivery plan
    public void processDeliveries() {
    long processStartTime = System.currentTimeMillis();//Record start time
    
     // Print parcel order before processing
    System.out.println("\nParcel processing order:");
    
    List<Parcel> debugList = new ArrayList<>();//temporary list to hold parcels
    while (!parcelHeap.isEmpty()) {  //loops until all parcels are removed from the heap
        Parcel p = parcelHeap.popMax();
        debugList.add(p);  //add the parcel to the temporary list
        System.out.println("- " + p.getId() + " (Priority: " + p.getPriority() + 
                          ", Deadline: " + (p.getDeadline() - processStartTime)/60000 + "min)");
    }
    // Re-add parcels to heap
    for (Parcel p : debugList) {
        parcelHeap.add(p);
    }
    // Starts the real delivery processing loop
    while (!parcelHeap.isEmpty()) {
        Parcel parcel = parcelHeap.popMax();
        assignVehicleToParcel(parcel, processStartTime);
        }
    }

    //assign the nearest available vehicle
    private void assignVehicleToParcel(Parcel parcel, long processStartTime) {
    Vehicle bestVehicle = null;
    int minTime = Integer.MAX_VALUE;
    
    // Convert to minutes for consistent comparison
    //Calculates how many minutes are left until the parcel's deadline
        long remainingMinutes = (parcel.getDeadline() - processStartTime) / (60 * 1000);

        // First check vehicles in destination zone
        List<Vehicle> destinationVehicles = vehicleHash.getVehiclesByZone(parcel.getDeliveryLocation());
        for (Vehicle vehicle : destinationVehicles) {
            if (vehicle.isAvailable()) {
                bestVehicle = vehicle;
                minTime = 0;
                break;
            }
        }

        // If not found, check all vehicles
        if (bestVehicle == null) {
            for (Vehicle vehicle : vehicleHash.getAllVehicles()) {
                if (vehicle.isAvailable()) {
                    //Calculate Travel Time
                    Map<String, Integer> distances = cityMap.shortestPath(vehicle.getCurrentLocation());
                    int travelTime = distances.getOrDefault(parcel.getDeliveryLocation(), Integer.MAX_VALUE);
                    
                    // Found a faster vehicle than current best and Vehicle can arrive before deadline
                    if (travelTime < minTime && travelTime <= remainingMinutes) {
                        minTime = travelTime;
                        bestVehicle = vehicle;
                    }
                }
            }
        }
        //assign the best vehicle and print output
        if (bestVehicle != null) {
            bestVehicle.setAvailable(false);
            vehicleHash.updateVehicleLocation(bestVehicle, parcel.getDeliveryLocation());
            
            System.out.println(
            """
            ---------------------------------------------
            Parcel Assignment Details:
              Parcel ID      : """ + parcel.getId() + "\n" +
            "  Priority       : " + parcel.getPriority() + "\n" +
            "  Destination    : " + parcel.getDeliveryLocation() + "\n" +
            "  Vehicle ID     : " + bestVehicle.getId() + "\n" +
            "  Travel Time    : " + minTime + " minutes\n" +
            "---------------------------------------------"
);

            
            } else {
            System.out.println("No vehicle available for " + parcel.getId() 
                         + " (Deadline: " + remainingMinutes + " min)");

        }
    }

    
    //Data input codes for the system
    public static void main(String[] args) {
        DeliverySystem system = new DeliverySystem();
        
        
        // User input for zones
        try (Scanner scanner = new Scanner(System.in)) {
            // User input for zones
            System.out.println("Enter number of city zones:");
            int zoneCount = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter zone names (one per line):");
            for (int i = 0; i < zoneCount; i++) {
                String zone = scanner.nextLine().trim();
                system.addZone(zone);
            }
            
            // User input for roads
            System.out.println("Enter number of roads:");
            int roadCount = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter roads details: (source, destination, travelTimeInMinutes)");
            for (int i = 0; i < roadCount; i++) {
                String[] parts = scanner.nextLine().trim().split(" ");
                if (parts.length == 3) {
                    system.addRoad(parts[0], parts[1], Integer.parseInt(parts[2]));
                } else {
                    System.out.println("Invalid input. Please enter: source, destination time");
                    i--;
                }
            }
            
            // User input for vehicles
            System.out.println("Enter number of vehicles:");
            int vehicleCount = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter vehicles details: (vehicleId, Location, capacity)");
            for (int i = 0; i < vehicleCount; i++) {
                String[] parts = scanner.nextLine().trim().split(" ");
                if (parts.length == 3) {
                    system.addVehicle(new Vehicle(parts[0], parts[1], Integer.parseInt(parts[2])));
                } else {
                    System.out.println("Invalid input. Please enter: id location capacity");
                    i--;
                }
            }
            
            // User input for parcels
            System.out.println("Enter number of parcels:");
            int parcelCount = Integer.parseInt(scanner.nextLine());
            long currentTime = System.currentTimeMillis();
            System.out.println("Enter parcels details: (parcelId, deliveryLocation, deadlineInMinutes, priority)");
            for (int i = 0; i < parcelCount; i++) {
                String[] parts = scanner.nextLine().trim().split(" ");
                if (parts.length == 4) {
                    long deadline = currentTime + Integer.parseInt(parts[2]) * 60 * 1000L;
                    system.addParcel(new Parcel(
                            parts[0],
                            parts[1],
                            deadline,
                            currentTime,
                            Integer.parseInt(parts[3])
                    ));
                } else {
                    System.out.println("Invalid input. Please enter: id location deadlineMinutes priority");
                    i--;
                }
            }
            
            System.out.println("\nProcessing delivery plan...");
            system.processDeliveries();
        }
    }
}

