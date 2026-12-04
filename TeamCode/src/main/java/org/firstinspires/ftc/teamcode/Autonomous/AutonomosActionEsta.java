package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Barreira;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.IntakeBioBuzz;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste.LancadorTuning.LancadorTune;
@Disabled
@Autonomous(name = "AutonomosActionEsta")
public class AutonomosActionEsta extends LinearOpMode {

    AutonomousConfig autonomousConfig = new AutonomousConfig();
    LancadorTune lancador = new LancadorTune();
    Barreira barreira = new Barreira();
    private IntakeBioBuzz intakeBioBuzz;

    private DcMotor MDT, MDF, MET, MEF;

    private IMU imu;

    double ForwardTicksPerInch = 1.0 /0.002971975608700943;
    double StrafeTicksPerInch = 1.0/0.0030877067715952868;

    @Override
    public void runOpMode() {

        //autonomousConfig.init(hardwareMap);
        lancador.init(hardwareMap);
        barreira.init(hardwareMap, gamepad2);
        intakeBioBuzz = new IntakeBioBuzz(hardwareMap, gamepad2);


        waitForStart();

        while (opModeIsActive()){
            autonomousConfig.Forward(0.5,0.5,0.5,0.5, 26.8, 1);//frente
            autonomousConfig.Strafe(-0.5,0.5,0.5,-0.5,51.8, -1);//direita

        }

    }
}
