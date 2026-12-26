package com.mohamedrabiile.user;

import java.util.UUID;

public class UserDao {
    private static final User[] users;

    static {
        users = new User[]{
                new User(UUID.fromString("8ca51d2b-aaaf-4bf2-834a-e02964e10fc3"), "Mohamed"),
                new User(UUID.fromString("b10d126a-3608-4980-9f9c-aa179f5cebc3"), "Idman"),

        };
    }

    public static User[] getUsers() {
        return users;
    }

    public static User findUserById(UUID userId) {
        if (userId != null)
            for (User user : users) {
                if (user.getId().equals(userId)) {
                    return user;
                }
            }
        return null;
    }
}
