package org.firstinspires.ftc.teamcode.TeleOpBioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Barreira  {
    private Servo barreira;
    private HardwareMap hardwareMap;
    private Gamepad gamepad2;
    boolean B_pressionado;


    public void init(HardwareMap hardwareMap, Gamepad gamepad2) {

        this.hardwareMap = hardwareMap;
        this.gamepad2 = gamepad2;

        barreira = hardwareMap.get(Servo.class, "barreira" );

        barreira.setDirection(Servo.Direction.FORWARD);

        B_pressionado = false;
    }

    public void B_barreira(double positionF, double positionI ){

        if (gamepad2.b && !gamepad2.start){
            if (!B_pressionado) {
                barreira.setPosition(positionF);
                B_pressionado = true;


            }else if (B_pressionado) {
                barreira.setPosition(positionI);
                B_pressionado = false;

            }
        }
    }
    public void B_Moveauto(double position){
        barreira.setPosition(position);
    }

    public void B_ReturnAuto(double ComeBack){
        barreira.setPosition(ComeBack);
    }
}

