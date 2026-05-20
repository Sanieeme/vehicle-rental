package com.vehiclerental;

import com.vehiclerental.model.Customer;
import com.vehiclerental.model.Rental;
import com.vehiclerental.model.RentalStatus;
import com.vehiclerental.model.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RentalTest {
    @Test
    void shouldCreatePendingRental() {
        Customer customer = new Customer(1, "John");
        Vehicle vehicle = new Vehicle("GP123", "Toyota");

        Rental rental = new Rental(1, customer, vehicle);

        assertEquals(RentalStatus.PENDING, rental.status());
    }

    @Test
    void shouldUpdateRentalStatus() {
        Customer customer = new Customer(1, "John");
        Vehicle vehicle = new Vehicle("GP123", "Toyota");

        Rental rental = new Rental(1, customer, vehicle);

        rental.updateStatus(RentalStatus.ACTIVE);

        assertEquals(RentalStatus.ACTIVE, rental.status());
    }
}
