package fr.kwaaac.first;

public class SafeBreaker {
    private static final int MAX_ROTATION = 100;

    private int current = 50;

    private int counter = 0;

    public void breakLoop(int rotation) {
        current = (current + rotation) % MAX_ROTATION;
        if (current < 0) current = MAX_ROTATION + current;
        if (current == 0) counter++;
    }

    public int counter() {
        return counter;
    }
}
