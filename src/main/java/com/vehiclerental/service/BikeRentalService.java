package com.vehiclerental.service;

import com.vehiclerental.model.Rental;

public class BikeRentalService extends  RentalService {
    public BikeRentalService(String serviceName) {
        super(serviceName);
    }

    @Override
    protected void prepareVehicle(Rental rental){
        System.out.println(serviceName() + " prepared bike for " + rental.customer());
    }
}

