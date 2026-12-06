package org.firstinspires.ftc.teamcode;

public class SpeedCalc {
    public static double f(double x) {
        return (-15.88541667 * Math.pow(x, 4)) + (38.64583333 * Math.pow(x, 3)) - (30.73958333 * Math.pow(x, 2)) + (12.02916667 * x) - 1.25;
    }
   public static double calcMs(double power) {
        double factor = f(power);
        return power * factor;
    }
}
