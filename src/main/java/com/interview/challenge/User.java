package com.interview.challenge;

import java.util.UUID;

public class User {

    UUID id;

    public User(String id) {
        this.id = UUID.fromString(id);
    }


}
