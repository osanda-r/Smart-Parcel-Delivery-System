/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.logistics.delivery.model;

/**
 *
 * @author LapMaster
 */

//Represents a parcel delivery request.
public class Parcel implements Comparable<Parcel> { //Allows parcels to be compared/sorted based on priority and deadline
    
    private final String id;                // Unique parcel ID
    private final String deliveryLocation;  // Destination zone
    private final long deadline;            // Delivery deadline (timestamp)
    private final long orderTime;           // Time of order (timestamp)
    private final int priority;             // Priority (higher = more urgent)

    
    //initialize a parcel objects
    public Parcel(String id, String location, long deadline, long orderTime, int priority) {
        this.id = id;
        this.deliveryLocation = location;
        this.deadline = deadline;
        this.orderTime = orderTime;
        this.priority = priority;
    }
    
 
 //Defines how parcels are ordered in a priority queue (max-heap) METHOD

  @Override
    public int compareTo(Parcel other) {
        // compare by priority
        if (this.priority != other.priority) {
            return Integer.compare(this.priority, other.priority);  
        }
        // If priority equal, compare by deadline
        if (this.deadline != other.deadline) {
            return Long.compare(this.deadline, other.deadline);  
        }
        
        //If deadlines equal, compare by ordertime
        return Long.compare(this.orderTime, other.orderTime);  
    }
    
    // Getters for other classes to access parcel details
    public String getId() { return id; }
    public String getDeliveryLocation() { return deliveryLocation; }
    public long getDeadline() { return deadline; }
    public long getOrderTime() { return orderTime; }
    public int getPriority() { return priority; }
}

