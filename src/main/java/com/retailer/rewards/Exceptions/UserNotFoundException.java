package com.retailer.rewards.Exceptions;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(Long id) {
        super("User id: " + id + " doesn't exist");
    }

}
