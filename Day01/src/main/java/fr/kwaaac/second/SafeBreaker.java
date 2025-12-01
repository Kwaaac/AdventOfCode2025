package fr.kwaaac.second;

public class SafeBreaker {
    private static final int MAX_ROTATION = 100;

    private int current = 50;

    private int counter = 0;

    private int breakDownRotation(int rotation) {
        if (rotation < 0) {
            return ((rotation * -1) % MAX_ROTATION) * -1;
        }

        return rotation % MAX_ROTATION;
    }

    public void breakLoop(int rotation) {
        int move = current + breakDownRotation(rotation);

        counter += Math.abs(rotation / MAX_ROTATION);

        if (current != 0 && (move > MAX_ROTATION || move < 0)) {
            counter++;
        }

        current = move % MAX_ROTATION;

        if (current < 0) current = MAX_ROTATION + current;
        if (current == 0) counter++;
    }

    public int counter() {
        return counter;
    }
}
