package com.example.week_11_android;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
// This is a custom iterator which does manual iteration through Player collection.
public class PlayerIterator implements Iterator<Player> {
    private List<Player> players;
    private int index = 0;

    public PlayerIterator(List<Player> players) {
        this.players = players;
    }

    public boolean hasNext() {
        return index < players.size();
    }

    public Player next() {
        if(!hasNext()) throw new NoSuchElementException();
        return players.get(index++);
    }
}

