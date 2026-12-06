package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

public class Button {
    Debouncer d;
    ElapsedTime timer;
    boolean ticked = false;

    public Button() {
        d = new Debouncer(30);
        timer = new ElapsedTime();
    }

    boolean tick(double state) {
        if (d.isTicked(timer.milliseconds())) {
            if (d.calculateAverageOfNumber() > 0.9) {
                if (ticked) {
                    return false;
                } else {
                    ticked = true;
                    return true;
                }
            }
        }
        ticked = false;

        d.append(state);

        return false;
    }
}
