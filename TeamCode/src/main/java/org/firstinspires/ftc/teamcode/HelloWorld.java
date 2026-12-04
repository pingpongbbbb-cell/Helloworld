package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Menual controll", group = "Linear Opmode")
public class HelloWorld extends LinearOpMode {
    private DcMotor leftDrive = null;
    private DcMotor rightDrive = null;
    private final double[] gears = {0.25, 0.5, 0.75, 1};
    private int currentGears;

    @Override
    public void runOpMode() {
        leftDrive = hardwareMap.get(DcMotor.class, "leftDrive");
        rightDrive = hardwareMap.get(DcMotor.class, "rightDrive");

        Debouncer aButton = new Debouncer(100);
        ElapsedTime timer = new ElapsedTime();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (aButton.isTicked(timer.milliseconds()) && aButton.calculateAverageOfNumber() > 0.9) {
                if (currentGears < 3) {
                    currentGears += 1;
                } else {
                    currentGears = 0;
                }
            }

            double motorPowerFactor = gears[currentGears];

            leftDrive.setPower(
                    (this.gamepad1.left_stick_y + this.gamepad1.right_stick_x
                    ) / -2 * motorPowerFactor
            );
            rightDrive.setPower(
                    (this.gamepad1.right_stick_y + this.gamepad1.left_stick_x
                    ) / 2 * motorPowerFactor
            );
            telemetry.addData("Left Motor Power", leftDrive.getPower());
            telemetry.addData("Right Motor Power", rightDrive.getPower());
            telemetry.addData("Gear", motorPowerFactor);
            telemetry.addData("Status", "Running");

            telemetry.update();

            aButton.append(this.gamepad1.a ? 1 : 0);
        }
    }
}