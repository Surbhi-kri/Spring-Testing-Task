package org.example;

import org.springframework.stereotype.Component;

@Component
public class TestStateHolder {

    private int counter;

    public int getCounter() {
        return counter;
    }

    public void increment() {
        counter++;
    }
}
