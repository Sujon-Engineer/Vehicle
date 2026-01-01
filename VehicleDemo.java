/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicle;

/**
 *
 * @author sujon
 */

public class VehicleDemo {
      private String model;
        private String brand;
        private double price;
        private String color;
        
        public VehicleDemo(String model, String brand, String color, double price){
            this.brand = brand;
            this.color = color;
            this.price = price;
            this.model = model;
        }
        public void display(){
            System.out.println("-- Vehicle all details --");
            System.out.println("Model: "+ model);
            System.out.println("Brand: "+ brand);
            System.out.println("Color: "+ color);
            System.out.println("Price: "+ price);
        }

    
}
