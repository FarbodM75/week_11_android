package com.example.week_11_android;

public class Player implements SoccerEntity {
    private String name, country, position, team;
    private int age, jerseyNumber;
    // constructor
    public Player(String name, int age, String country, String position, String team, int jerseyNumber) {
        this.name = name;
        this.age = age;
        this.country = country;
        this.position = position;
        this.team = team;
        this.jerseyNumber = jerseyNumber;
    }
    // Getters
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getCountry() {
        return country;
    }
    public String getPosition() {
        return position;
    }
    public String getTeam() {
        return team;
    }
    public int getJerseyNumber() {
        return jerseyNumber;
    }
}