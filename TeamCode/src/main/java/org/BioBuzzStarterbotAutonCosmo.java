package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "BioBuzz StarterBot Cosmo Auto")
public class BioBuzzStarterbotAutonCosmo extends LinearOpMode {

    // Hardware declarations
    private DcMotor leftFrontDrive;
    private DcMotor leftBackDrive;
    private DcMotor rightFrontDrive;
    private DcMotor rightBackDrive;

    private ElapsedTime timer = new ElapsedTime();

    @Override
    public void runOpMode() {

        // 1. Initialize hardware
        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class, "left_back_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "right_front_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");

        // 2. Configure motor directions
        leftFrontDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        leftBackDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotorSimple.Direction.REVERSE);

        // 3. Configure motor behavior
        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // 4. Wait for autonomous to start
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        if (opModeIsActive()) {
            // 5. Autonomous instructions go here
            timer.reset();
            while (opModeIsActive() && timer.seconds() < 0.4) {
                leftFrontDrive.setPower(0.8);
                leftBackDrive.setPower(0.8);
                rightFrontDrive.setPower(0.8);
                rightBackDrive.setPower(0.8);
            }

            timer.reset();
            while (opModeIsActive() && timer.seconds() < 0.35) {
                leftFrontDrive.setPower(0.8);
                leftBackDrive.setPower(-0.8);
                rightFrontDrive.setPower(-0.8);
                rightBackDrive.setPower(0.8);
            }

            timer.reset();
            while (opModeIsActive() && timer.seconds() < 0.3) {
                leftFrontDrive.setPower(-0.8);
                leftBackDrive.setPower(-0.8);
                rightFrontDrive.setPower(-0.8);
                rightBackDrive.setPower(-0.8);
            }
        }

        // 6. Stop all motors
        stopDrive();
    }

    // Helper method to stop drivetrain
    private void stopDrive() {
        leftFrontDrive.setPower(0);
        leftBackDrive.setPower(0);
        rightFrontDrive.setPower(0);
        rightBackDrive.setPower(0);
    }
}