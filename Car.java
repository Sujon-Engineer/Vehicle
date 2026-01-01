/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicle;

/**
 *
 * @author sujon
 */
public class Car extends VehicleDemo {
    private int numberOfDoors;
    private boolean isAutomatic;

    public Car(int numberOfDoors, boolean isAutomatic, String model, String brand, String color, double price) {
        super(model, brand, color, price);
        this.numberOfDoors = numberOfDoors;
        this.isAutomatic = isAutomatic;
    }
    
    public void display(){
        super.display();
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Transmission: " + (isAutomatic ? "Automatic" : "Manual"));
        System.out.println("Type: Car");
        System.out.println("---------------------------");
        
    } 
    
}
