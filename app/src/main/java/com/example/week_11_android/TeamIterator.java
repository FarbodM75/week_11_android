package com.example.week_11_android;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
// This is a custom iterator which does manual iteration through Team collection.
public class TeamIterator implements Iterator<Team> {
    private List<Team> teams;
    private int index = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    public boolean hasNext() {
        return index < teams.size();
    }

    public Team next() {
        if(!hasNext()) throw new NoSuchElementException();
        return teams.get(index++);
    }
}
