package org.firstinspires.ftc.teamcode.TeleOpBioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
@Disabled
@TeleOp (name= "Barreira", group = "OpMode")
public class Barreira extends OpMode {
    private Servo barreira;
    private HardwareMap hardwareMap;
    private Gamepad gamepad2;
    boolean B_pressionado;

    public Barreira(HardwareMap hardwareMap, Gamepad gamepad2){
        this.hardwareMap = hardwareMap;
        this.gamepad2 = gamepad2;
        init();
    }
    @Override
    public void init() {
        barreira = hardwareMap.get(Servo.class, "barreira" );

        barreira.setDirection(Servo.Direction.FORWARD);

        B_pressionado = false;
    }

    @Override
    public void loop() {

        //B_barreira(1);
    }
    public void B_barreira(double position){
        if (gamepad2.b && !gamepad2.start){
            if (!B_pressionado) {
                barreira.setPosition(position);
                B_pressionado = true;

            }else if (B_pressionado) {
                barreira.setPosition(0.5);
                B_pressionado = false;

            }

        }
    }

}
