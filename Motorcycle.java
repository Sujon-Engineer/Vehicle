/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicle;

/**
 *
 * @author sujon
 */
public class Motorcycle extends VehicleDemo {
    private boolean hasSidecar;
    private int engineCapacityCC;

    public Motorcycle(boolean hasSidecar, int engineCapacityCC, String model, String brand, String color, double price) {
        super(model, brand, color, price);
        this.hasSidecar = hasSidecar;
        this.engineCapacityCC = engineCapacityCC;
    }

    @Override
    public void display() {
        super.display(); 
        System.out.println("hasSidecar = "+ hasSidecar);
        System.out.println("EngineCapaciter = "+ engineCapacityCC);
        
    }
}
