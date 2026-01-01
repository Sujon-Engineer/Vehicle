
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vehicle;

/**
 *
 * @author sujon
 */
import java.util.ArrayList;
import java.util.List;
public class Vehicle {
   static List<VehicleDemo> vehicleList = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("Hello World!");

       
        Car ob1 = new Car(4, true, "123456sd", "Toyota", "Red", 2500000);
        Motorcycle cruiser = new Motorcycle(false, 1234, "Iron 883", "Black", "3heii", 883);
        Car suv = new Car(4, true, "3he77sd", "Toyota", "White", 31000.75);

        // Add objects to the list
        vehicleList.add(ob1);
        vehicleList.add(cruiser);
        vehicleList.add(suv);

        
        System.out.println("\n--- Vehicle List ---\n");
        for (VehicleDemo v : vehicleList) {
            v.display();
        }
       
        
    }
}
