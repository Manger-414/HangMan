package org.example;

import org.example.util.Consts;

import java.util.List;

public class HangMan {
    private final List<String> states;
    private int currentState;

    public HangMan(){
        this.currentState = 0;
        this.states = List.of(
                Consts.ZERO,
                Consts.FIRST,
                Consts.SECOND,
                Consts.THIRD,
                Consts.FOURTH,
                Consts.FIFTH,
                Consts.SIXTH,
                Consts.SEVENTH,
                Consts.EIGHTH
        );
    }

    public int getCurrentState() {
        return currentState;
    }

    public String getCurrentStateImage() {
        return states.get(currentState);
    }

    public void increaseCurrentState() {
        currentState++;
    }
}
