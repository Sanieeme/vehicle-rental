package com.vehiclerental.model;

public class Rental {
    private int rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private RentalStatus status;

    public Rental(int rentalId, Customer customer, Vehicle vehicle) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.status = RentalStatus.PENDING;
    }
    public int rentalId() {
        return rentalId;
    }
    public Customer customer() {
        return customer;
    }
    public Vehicle vehicle() {
        return vehicle;
    }
    public RentalStatus status() {
        return status;
    }
    public void updateStatus(RentalStatus status) {
        this.status = status;
    }
    @Override
    public String toString() {
        return rentalId + " " + customer + " " + vehicle + " " + status;
    }
}
