package com.vehiclerental;

import com.vehiclerental.model.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {
    @Test
    void shouldCreateVehicle() {
        Vehicle vehicle = new Vehicle("GP123", "Toyota");

        assertEquals("GP123", vehicle.registrationNumber());
        assertEquals("Toyota", vehicle.brand());
        assertTrue(vehicle.isAvailable());
    }

    @Test
    void shouldRentOutVehicle() {
        Vehicle vehicle = new Vehicle("GP123", "Toyota");

        vehicle.rentOut();

        assertFalse(vehicle.isAvailable());
    }
}
