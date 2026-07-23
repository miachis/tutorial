package com.miachi;

public class Human {
    private int eyes = 2;
    String name;

    // this is the constructor, the name of the Class and Constructor must be the same
    public Human (String humanName) {
        this.name = humanName;
    }

    public String getName() {
        return this.name;
    }

    public int getEyes() {
        return this.eyes;
    }

    public void setName(String humanName) {
        this.name = humanName;
    }
}
