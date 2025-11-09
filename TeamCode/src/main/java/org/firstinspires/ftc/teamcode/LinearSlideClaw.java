package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp (name = "Linear Slide Claw")
public class LinearSlideClaw extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {

        Servo gripperServo= hardwareMap.get(Servo.class, "gripperServo");
        Servo clawLeftServo= hardwareMap.get(Servo.class, "clawLeftServo");
        Servo clawRightServo = hardwareMap.get(Servo.class, "clawRightServo");
        Servo slideLeftServo = hardwareMap.get(Servo.class, "slideLeftServo");
        Servo slideRightServo = hardwareMap.get(Servo.class, "slideRightServo");

        waitForStart();

        if(isStopRequested()) return;

        while (opModeIsActive()) {

            while (gamepad1.x) {
                clawRightServo.setPosition(0);
                clawLeftServo.setPosition(1);}

            while (gamepad1.b){
                clawRightServo.setPosition(1);
                clawLeftServo.setPosition(0);}

            while (gamepad1.y){
                slideLeftServo.setPosition(1);
                slideRightServo.setPosition(0);}

            while (gamepad1.a){
                slideLeftServo.setPosition(0);
                slideRightServo.setPosition(1);}

            while (gamepad1.left_bumper){
                gripperServo.setPosition(1);}

            while (gamepad1.right_bumper){
                gripperServo.setPosition(0);}
        }
    }
}