package com.mohamedrabiile.car;

import java.util.UUID;

public class CarService {
// private  CarDao carDao = new CarDao();
 
 public Car[] getCars(){
     return CarDao.getCars();
 }
    public Car findCarById(UUID carId){
//     if (findCarById(carId) == null){
//         throw new IllegalArgumentException("Car not found");
//     }

     return CarDao.findCarById(carId);
    }

}
