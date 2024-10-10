package com.fxui.util;

import java.util.Optional;

import com.core.User;
import com.fxui.DirectUserManagerAccess;

public class GetUser {

    public static User getUser() {
        Optional<User> user = DirectUserManagerAccess.getInstance().getUserManager()
            .getUsers()
            .stream().
            filter((u) -> u.getUsername().equals(DirectUserManagerAccess.getInstance().getUsername()))
            .findFirst();

        if (!user.isPresent()) {
            throw new IllegalStateException("Something went wrong in locating the user");
        }

        return user.get();
    }
}
