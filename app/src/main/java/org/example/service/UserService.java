package org.example.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public class UserService {

    @Getter
    @Setter
    @AllArgsConstructor
    public class User{
        private String name;
        private int age;
        private String address;
    }

    private User user;

    public void logIn(){
        System.out.println("User Logging in");
    }

    public void logOut(){
        System.out.println("User Logging out");
    }
}
