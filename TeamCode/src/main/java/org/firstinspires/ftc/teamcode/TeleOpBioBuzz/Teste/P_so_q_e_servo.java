package org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
@Disabled
@TeleOp(name = "P_so_q_e_servo", group = "OpMode")
public class P_so_q_e_servo  extends OpMode {



   private Servo sahur;

   private Servo tung2;
   private HardwareMap hardwareMap;

   private Gamepad gamepad1;

    private Telemetry telemetry;



    public P_so_q_e_servo(HardwareMap hardwareMap, Gamepad gamepad2, Telemetry telemetry) {

        this.hardwareMap = hardwareMap;
        this.gamepad2 = gamepad2;
        this.telemetry = telemetry;

        init();
    }
    @Override
    public void init() {


        sahur = hardwareMap.get(Servo.class,"sahur");
        tung2 = hardwareMap.get(Servo.class,"tung2");

        sahur.setPosition(0.5);
        tung2.setPosition(0.5);

        sahur.setDirection(Servo.Direction.FORWARD);;
        tung2.setDirection(Servo.Direction.REVERSE);




    }

    @Override
    public void loop() {














    }
}