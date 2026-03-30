package com.example.week_11_android;
// a class that represents team, with constructor and getters.
public class Team implements SoccerEntity {
    private String name, country, league, stadium;
    private int foundedYear;
    // constructor
    public Team(String name, String country, String league, String stadium, int foundedYear) {
        this.name = name; this.country = country; this.league = league;
        this.stadium = stadium; this.foundedYear = foundedYear;
    }
    //Getters
    public String getName() {
        return name;
    }
    public String getCountry() {
        return country;
    }
    public String getLeague() {
        return league;
    }
    public String getStadium() {
        return stadium;
    }
    public int getFoundedYear() {
        return foundedYear;
    }
}
