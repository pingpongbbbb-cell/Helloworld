package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Menual controll", group = "Linear Opmode")
public class HelloWorld extends LinearOpMode {
    private final double[] gears = {0.25, 0.5, 0.75, 1};

    private DcMotor Ball = null;
    private DcMotor leftDrive = null;
    private DcMotor rightDrive = null;
    private DcMotor Shoot = null;
    private int currentGears;
    private final ElapsedTime rampTimer = new ElapsedTime();
    private final double startPower = 0.0;
    private final double targetPower = 1.0;
    private final double rampDurationSec = 0.3;

    @Override
    public void runOpMode() {
        leftDrive = hardwareMap.get(DcMotor.class, "leftDrive");
        rightDrive = hardwareMap.get(DcMotor.class, "rightDrive");
        Shoot = hardwareMap.get(DcMotor.class, "Shoot");
        Ball = hardwareMap.get(DcMotor.class, "Ball");


        Button aButton = new Button();
        Button triggerButton = new Button();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
                if (aButton.tick(this.gamepad1.a ? 1 : 0)) {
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

            double progress = Math.min(1.0, rampTimer.seconds() / rampDurationSec);
            double currentPower = startPower + (targetPower - startPower) * progress;

            if (gamepad2.right_trigger >= 0.8) {
                Ball.setPower(1.0);
            }
                else {
                Ball.setPower(0.0);
            }



            telemetry.addData("Left Motor Power", leftDrive.getPower());
            telemetry.addData("Right Motor Power", rightDrive.getPower());
            telemetry.addData("Gear", motorPowerFactor);
            telemetry.addData("Status", "Running");

            Shoot.setPower(currentPower);
            telemetry.addData("Power", "%.2f", currentPower);
            telemetry.addData("Shoot power motor", Shoot.getPower());
            telemetry.addData("Status", "Shoot");

            telemetry.addData("Shoot power motor", Shoot.getPower());
            telemetry.addData("Status", "Shoot");

            telemetry.update();

        }



        }
    }
