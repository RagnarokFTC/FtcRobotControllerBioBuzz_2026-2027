package org.firstinspires.ftc.teamcode.TeleOpBioBuzz;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class TirarDoFlower {

    private Servo flower;
    private Gamepad gamepad1;
    private HardwareMap hardwareMap;

    public void init(HardwareMap hardwareMap, Gamepad gamepad){

        this.gamepad1 = gamepad;
        this.hardwareMap = hardwareMap;

        flower = hardwareMap.get(Servo.class, "flower");

        flower.setDirection(Servo.Direction.REVERSE);


    }

    public void MovimentacaoTeleOp(double positionF, double positionI){
        if (gamepad1.right_bumper){
            flower.setPosition(positionF);
            Wait(400);
            flower.setPosition(positionI);
            Wait(400);
        }
        else {
            flower.setPosition(positionI);
        }

    }
    public void Wait(int milissecs){//função que implementa o tempo de espera
        try {
            Thread.sleep(milissecs);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
