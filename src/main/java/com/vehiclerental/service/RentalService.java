package com.vehiclerental.service;

import com.vehiclerental.model.Customer;
import com.vehiclerental.model.Rental;
import com.vehiclerental.model.RentalStatus;
import com.vehiclerental.model.Vehicle;

import java.util.*;

public abstract class RentalService {
    private String serviceName;
    private Map<String, Vehicle> vehicles;
    private List<Rental> rentals;
    private int rentalCounter;

    public RentalService(String serviceName) {
        this.serviceName = serviceName;
        this.vehicles = new HashMap<>();
        this.rentals = new ArrayList<>();
        this.rentalCounter = 0;
    }
    public void addVehicle(Vehicle vehicle) {
        vehicles.put(vehicle.registrationNumber(), vehicle);
    }
    public Vehicle getVehicle(String registrationNumber) {
        return vehicles.getOrDefault(registrationNumber, null);
    }
    public Map<String, Vehicle> getAllVehicles() {
        return Collections.unmodifiableMap(vehicles);
    }
    public Rental createRental(Customer customer, String registrationNumber) {
        Vehicle vehicle = vehicles.get(registrationNumber);
        if (vehicle == null) {
            throw new IllegalArgumentException();
        }
        if (!vehicle.isAvailable()) {
            throw new IllegalArgumentException("Vehicle already rented");
        }
        Rental rental = new Rental(++rentalCounter, customer, vehicle);
        rentals.add(rental);
        return rental;
    }
    public Rental processNextRental() {
        for (Rental rental : rentals) {
            if (rental.status().equals(RentalStatus.PENDING)){
                rental.updateStatus(RentalStatus.ACTIVE);
                prepareVehicle(rental);
                rental.vehicle().rentOut();
                rental.customer().rentVehicle(rental.vehicle());
                return rental;
            }
        }
        return null;
    }
    public List<Rental> rentals() {
        return Collections.unmodifiableList(rentals);
    }
    public String serviceName() {
        return serviceName;
    }
    protected abstract void prepareVehicle(Rental rental);
}
