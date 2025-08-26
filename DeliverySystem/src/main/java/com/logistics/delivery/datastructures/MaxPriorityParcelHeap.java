/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.logistics.delivery.datastructures;

/**
 *
 * @author LapMaster
 */

import com.logistics.delivery.model.Parcel;
import java.util.ArrayList;
import java.util.Collections;


//max heap for managing parcel request by priority(use an Arrylist)
public class MaxPriorityParcelHeap {
    private final ArrayList<Parcel> heap = new ArrayList<>();
//Implements a max-heap using an ArrayList.  Provide access to elements and dynamic resizing

    // insert a parcel into the heap
    public void add(Parcel parcel) {
        heap.add(parcel);
        moveUp(heap.size() - 1);
    }

    //remove and return the highest priority parcel
    public Parcel popMax() {
        if (isEmpty()) return null; //handle empty heap
        Parcel max = heap.get(0); //save root
        heap.set(0, heap.get(heap.size() - 1));//move last element
        heap.remove(heap.size() - 1);//remove last element
        moveDown(0);//restore heap
        return max;//return max
    }

    //Maintains heap property after insertion.
    private void moveUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;   //calculate parent index If current > parent, swap them
            if (heap.get(index).compareTo(heap.get(parent)) > 0) {
                Collections.swap(heap, index, parent);
                index = parent;   //move to parent position
            } else break;   //Stop when heap property is satisfied
        }
    }

    //Maintains heap property after removing
    private void moveDown(int index) {
        int size = heap.size();
        while (index < size) {
            int left = 2 * index + 1;  //left child index
            int right = 2 * index + 2;  //right child index
            int largest = index;   //aasume current is largest

            
            // Compare with left child
            if (left < size && heap.get(left).compareTo(heap.get(largest)) > 0) 
                largest = left;
            
            // Compare with right child
            if (right < size && heap.get(right).compareTo(heap.get(largest)) > 0)
                largest = right;
            
            
            // if larger child found swap and continue
            if (largest != index) {
                Collections.swap(heap, index, largest);
                index = largest;
            } else break; //stop the heap
        }
    }

    //check if the heap is empty
    public boolean isEmpty() { return heap.isEmpty(); }
}



