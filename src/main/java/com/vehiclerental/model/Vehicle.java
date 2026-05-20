package com.vehiclerental.model;

public class Vehicle {
    private String registrationNumber;
    private String brand;
    private boolean available;

    public Vehicle(String registrationNumber, String brand) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.available = true;
    }

    public String registrationNumber(){
        return this.registrationNumber;
    }
    public String brand(){
        return this.brand;
    }
    public boolean isAvailable(){
        return this.available;
    }
    public void rentOut(){
        this.available = false;
    }
    public void returnVehicle(){
        this.available = true;
    }
    public String toString(){
        return this.registrationNumber + " " + this.brand;
    }
}
