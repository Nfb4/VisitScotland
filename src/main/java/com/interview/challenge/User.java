package com.interview.challenge;

import java.util.UUID;

public class User {

    String id;

    public User() {
        this.id = UUID.randomUUID().toString();
    }
}
