package com.mohamedrabiile.user;

import java.util.UUID;

//import static com.mohamedrabiile.car.CarDao.findCarById;

public class UserService {
    public User[] getUsers() {
        return UserDao.getUsers();
    }

//    public User findCarById(UUID userId) {
//        return UserDao.findUserById(userId);
//    }

    public User findUserById(UUID userId) {
        if(userId == null)
            throw new IllegalArgumentException("User id cannot be a null");

        return UserDao.findUserById(userId);

    }
}
