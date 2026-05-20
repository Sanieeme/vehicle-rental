package com.vehiclerental;

import com.vehiclerental.model.Customer;
import com.vehiclerental.model.Rental;
import com.vehiclerental.model.RentalStatus;
import com.vehiclerental.model.Vehicle;
import com.vehiclerental.service.CarRentalService;
import com.vehiclerental.service.RentalService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RentalServiceTest {
    @Test
    void shouldAddVehicle() {
        RentalService service = new CarRentalService("FastCars");

        Vehicle vehicle = new Vehicle("GP123", "Toyota");

        service.addVehicle(vehicle);

        assertNotNull(service.getVehicle("GP123"));
    }

    @Test
    void shouldCreateRental() {
        RentalService service = new CarRentalService("FastCars");

        Vehicle vehicle = new Vehicle("GP123", "Toyota");
        Customer customer = new Customer(1, "John");

        service.addVehicle(vehicle);

        Rental rental = service.createRental(customer, "GP123");

        assertEquals(RentalStatus.PENDING, rental.status());
    }

    @Test
    void shouldProcessRental() {
        RentalService service = new CarRentalService("FastCars");

        Vehicle vehicle = new Vehicle("GP123", "Toyota");
        Customer customer = new Customer(1, "John");

        service.addVehicle(vehicle);

        service.createRental(customer, "GP123");

        Rental rental = service.processNextRental();

        assertEquals(RentalStatus.ACTIVE, rental.status());
    }

    @Test
    void shouldReturnNullWhenNoPendingRentals() {
        RentalService service = new CarRentalService("FastCars");

        assertNull(service.processNextRental());
    }

    @Test
    void shouldThrowIfVehicleMissing() {
        RentalService service = new CarRentalService("FastCars");

        Customer customer = new Customer(1, "John");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createRental(customer, "MISSING")
        );
    }

    @Test
    void shouldPreventDoubleRental() {
        RentalService service = new CarRentalService("FastCars");

        Vehicle vehicle = new Vehicle("GP123", "Toyota");
        Customer john = new Customer(1, "John");
        Customer sarah = new Customer(2, "Sarah");

        service.addVehicle(vehicle);

        service.createRental(john, "GP123");
        service.processNextRental();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createRental(sarah, "GP123")
        );
    }
}
