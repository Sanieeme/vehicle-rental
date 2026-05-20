package com.vehiclerental;
import com.vehiclerental.model.Customer;
import com.vehiclerental.model.Vehicle;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerTest {
    @Test
    void shouldAddVehicleToCustomer() {
        Customer customer = new Customer(1, "John");
        Vehicle vehicle = new Vehicle("GP123", "Toyota");

        customer.rentVehicle(vehicle);

        assertEquals(1, customer.rentedVehicles().size());
    }

    @Test
    void shouldUseDefensiveCopy() {
        Customer customer = new Customer(1, "John");

        List<Vehicle> list = customer.rentedVehicles();

        list.add(new Vehicle("BAD1", "Fake"));

        assertEquals(0, customer.rentedVehicles().size());
    }
}
