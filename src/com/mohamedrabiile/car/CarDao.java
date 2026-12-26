package com.mohamedrabiile.car;

import java.math.BigDecimal;
import java.util.UUID;

public class CarDao {
    private static final Car[] cars = {
            new Car(
                    UUID.fromString("a1234567-1234-4123-8123-123456789abc"),
                    "TOYOTA10001",
                    new BigDecimal("10.00"),
                    Brand.TOYOTA,
                    true

            ),
            new Car(
                    UUID.fromString("b2345678-2345-4234-8234-23456789abcd"),
                    "TELSA10002",
                    new BigDecimal("20.00"),
                    Brand.TESLA,
                    false
            ),
            new Car(
                    UUID.fromString("c3456789-3456-4345-8345-3456789abcde"),
                    "AUDI10003",
                    new BigDecimal("10.00"),
                    Brand.AUDI,
                    false
            )
    };

    public static Car[] getCars() {
        return cars;
    }

    public static Car findCarById(UUID carId) {
        if (carId != null)
            for (Car car : cars) {
                if (car.getId().equals(carId)) {
                    return car;
                }
            }
        return null;
    }

}
