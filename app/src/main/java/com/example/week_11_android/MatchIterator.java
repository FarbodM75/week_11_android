package com.example.week_11_android;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
// This is a custom iterator which does manual iteration through Match collection.
public class MatchIterator implements Iterator<Match> {
    private List<Match> matches;
    private int index = 0;

    public MatchIterator(List<Match> matches) {
        this.matches = matches;
    }

    public boolean hasNext() {
        return index < matches.size();
    }

    public Match next() {
        if(!hasNext()) throw new NoSuchElementException();
        return matches.get(index++);
    }
}
