package com.vehiclerental.model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int customerId;
    private String name;
    private List<Vehicle> rentedVehicles;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.rentedVehicles = new ArrayList<>();
    }
    public int customerId() {
        return customerId;
    }
    public String name() {
        return name;
    }
    public List<Vehicle> rentedVehicles() {
        return new ArrayList<>(rentedVehicles);
    }
    public void rentVehicle(Vehicle vehicle) {
        this.rentedVehicles.add(vehicle);
    }
    public void returnVehicle(Vehicle vehicle) {
        this.rentedVehicles.remove(vehicle);
    }

    public String toString(){
        return this.name + " " + this.customerId;
    }
}
