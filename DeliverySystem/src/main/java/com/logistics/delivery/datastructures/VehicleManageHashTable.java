/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.logistics.delivery.datastructures;

/**
 *
 * @author LapMaster
 */

import com.logistics.delivery.model.Vehicle;
import java.util.*;

//Use hash table foe efficient vehecale manage
public class VehicleManageHashTable {
    
    //master list of all vehicles
    private final List<Vehicle> allVehicles = new ArrayList<>();
    //list of vehicles in that zone(Hash table)
    private final Map<String, List<Vehicle>> vehiclesByZone = new HashMap<>();
    //list of vehicles with the capacity
    private final Map<Integer, List<Vehicle>> vehiclesByCapacity = new HashMap<>();

    //Methods
    public void addVehicle(Vehicle vehicle) {
        // Add to master list // for complete vehicle access
        allVehicles.add(vehicle);
        
        // Update zone index //for location-based lookups
        String zone = vehicle.getCurrentLocation();
        vehiclesByZone.computeIfAbsent(zone, k -> new ArrayList<>()).add(vehicle);
        
        // Update capacity index // for capacity-based lookups
        int capacity = vehicle.getCapacity();
        vehiclesByCapacity.computeIfAbsent(capacity, k -> new ArrayList<>()).add(vehicle);
    }

    
    //Moves vehicle to new zone and updates indices.
    public void updateVehicleLocation(Vehicle vehicle, String newZone) {
        // Remove from old zone
        String oldZone = vehicle.getCurrentLocation();
        List<Vehicle> oldZoneList = vehiclesByZone.get(oldZone);
        if (oldZoneList != null) oldZoneList.remove(vehicle);
        
        //Adds the vehicle to the list for the new zone in the hash table
        vehiclesByZone.computeIfAbsent(newZone, k -> new ArrayList<>()).add(vehicle);
        vehicle.setCurrentLocation(newZone);
    }

    
    // Returns vehicles in a specific zone
    public List<Vehicle> getVehiclesByZone(String zone) {
        return vehiclesByZone.getOrDefault(zone, Collections.emptyList());
    }

    //Returns vehicles with specific capacity
    public List<Vehicle> getVehiclesByCapacity(int capacity) {
        return vehiclesByCapacity.getOrDefault(capacity, Collections.emptyList());
    }

    //Returns read-only view of master list.
    public List<Vehicle> getAllVehicles() {
        return Collections.unmodifiableList(allVehicles);
    }
}