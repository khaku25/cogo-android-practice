package com.example.cogopractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

final class NumberOrder {
    static final int COUNT = 12;
    private final ArrayList<Integer> values = new ArrayList<>();
    private int next = 1;

    NumberOrder(Random random) {
        for (int n = 1; n <= COUNT; n++) values.add(n);
        Collections.shuffle(values, random);
    }

    int at(int index) { return values.get(index); }

    int next() { return next; }

    boolean done() { return next > COUNT; }

    boolean accept(int number) {
        if (done() || number != next) return false;
        next++;
        return true;
    }
}
