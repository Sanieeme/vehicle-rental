package com.vehiclerental.service;

import com.vehiclerental.model.Rental;

public class CarRentalService extends RentalService {
    public CarRentalService(String serviceName) {
        super(serviceName);
    }

    @Override
    protected void prepareVehicle(Rental rental){
        System.out.println(serviceName() + " prepared car for " + rental.customer());
    }
}
