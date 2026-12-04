package org.firstinspires.ftc.teamcode;

public class Debouncer {
    public Debouncer(int inEveryMs) {
        if (inEveryMs <= 0) {
            throw new IllegalArgumentException("inEveryMs must be greater than 0");
        }
        this.inEveryMs = inEveryMs;
    }

    private double sumOfNumber;
    private double times;
    private int inEveryMs;
    private boolean ticked;

    private double lastTickTime;
    private boolean initialized = false;

    public void append(double number) {
        sumOfNumber += number;
        times += 1;
    }

    public boolean isTicked(double timer) {
        if (!initialized) {
            lastTickTime = timer;
            initialized = true;
            return false;
        }

        if (timer < lastTickTime) {
            lastTickTime = timer;
            return false;
        }

        if (timer - lastTickTime >= inEveryMs) {
            lastTickTime = timer;
            ticked = true;
            return true;
        }

        return false;
    }

    public double calculateAverageOfNumber() {
        double average = (times == 0) ? 0.0 : (sumOfNumber / times);

        ticked = false;
        times = 0;
        sumOfNumber = 0;

        return average;
    }
}
