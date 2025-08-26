/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.logistics.delivery.model;

/**
 *
 * @author LapMaster
 */

//Represent the delivery vehicles
public class Vehicle {
    
    private final String id; //Unique vehicle ID
    private String currentLocation; //Vehicle current location 
    private final int capacity; //parcel capacity
    private boolean available; //check vehicle availability

    //Initializes a new vehicle with required properties
    public Vehicle(String id, String location, int capacity) {
        this.id = id;
        this.currentLocation = location;
        this.capacity = capacity;// maximum capacity
        this.available = true; //vehicle start as available
    }
    
    //Getters and Setters for vehicle details
    public String getId() { return id; }
    public String getCurrentLocation() { return currentLocation; }
    public int getCapacity() { return capacity; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setCurrentLocation(String location) { this.currentLocation = location; }
}

