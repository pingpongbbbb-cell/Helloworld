package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Test Robit Power", group = "Linear Opmode")
public class TestRobotPower extends LinearOpMode {
    private double []powers = {0.2, 0.4, 0.6, 0.8, 1};
    private int currentPower = 0;
    private double endTime = 0;
    private DcMotor leftDrive = null;
    private DcMotor rightDrive = null;

    @Override
    public void runOpMode() {
        ElapsedTime timer = new ElapsedTime();
        leftDrive = hardwareMap.get(DcMotor.class, "leftDrive");
        rightDrive = hardwareMap.get(DcMotor.class, "rightDrive");

        Debouncer aButton = new Debouncer(30);
        Debouncer xButton = new Debouncer(30);

        waitForStart();

        while (opModeIsActive()) {
            double motorPower = powers[currentPower];
            telemetry.addData("Current Power", motorPower);

            if (aButton.isTicked(timer.milliseconds()) && aButton.calculateAverageOfNumber() > 0.95) {
                if (currentPower <= 3) {
                    currentPower += 1;
                } else {
                    currentPower = 0;
                }
            }

            if (xButton.isTicked(timer.milliseconds()) && xButton.calculateAverageOfNumber() > 0.95) {
                endTime = timer.seconds() + 1;
            }

            if (endTime != 0 && endTime >= timer.seconds()) {
                leftDrive.setPower(motorPower);
                rightDrive.setPower(-motorPower);
            } else {
                leftDrive.setPower(0);
                rightDrive.setPower(0);
            }

            telemetry.addData("End Time", endTime);
            telemetry.addData("Timer", timer);
            telemetry.addData("Ms", SpeedCalc.calcMs(motorPower));

            telemetry.update();
            aButton.append(this.gamepad1.a ? 1 : 0);
            xButton.append(this.gamepad1.x ? 1 : 0);
        }
    }
}