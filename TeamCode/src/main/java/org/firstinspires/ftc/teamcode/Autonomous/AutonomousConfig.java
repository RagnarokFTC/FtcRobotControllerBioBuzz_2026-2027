package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.IntakeBioBuzz;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Lancador;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste.LancadorTuning.LancadorTune;

@Autonomous(name = "AutonomousConfig")
public class AutonomousConfig extends LinearOpMode {

    private Gamepad gamepad2;

    private IMU imu;

    LancadorTune lancadortune = new LancadorTune();

    private IntakeBioBuzz intakeBioBuzz;

    double ForwardTicksPerInch = 1.0 /0.002971975608700943;
    double StrafeTicksPerInch = 1.0/0.0030877067715952868;
    private DcMotor MEF, MET, MDT, MDF;

    @Override
    public void runOpMode(){

        intakeBioBuzz = new IntakeBioBuzz(hardwareMap,gamepad2);
        lancadortune.init(hardwareMap);


        //this.hardwareMap = hardwareMap;

        MEF = hardwareMap.get(DcMotor.class, "LeftDriveUp");
        MET = hardwareMap.get(DcMotor.class, "LeftDriveDown");
        MDF = hardwareMap.get(DcMotor.class, "RightDriveUp");
        MDT = hardwareMap.get(DcMotor.class, "RightDriveDown");

        // Definindo a direção dos motores
        MDF.setDirection(DcMotor.Direction.FORWARD);
        MDT.setDirection(DcMotor.Direction.FORWARD);
        MEF.setDirection(DcMotor.Direction.REVERSE);
        MET.setDirection(DcMotor.Direction.REVERSE);

        // Resetando e definindo que os motores não usarão seu encoder
        MDT.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);//Forward
        MEF.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);//Strafe
        MDF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        MEF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        MDT.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        MET.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        imu = hardwareMap.get(IMU.class, "imu");

        //Direção do ControlHub, ficar atento a isso
        RevHubOrientationOnRobot.LogoFacingDirection logoFacingDirection = RevHubOrientationOnRobot.LogoFacingDirection.LEFT;
        RevHubOrientationOnRobot.UsbFacingDirection usbFacingDirection = RevHubOrientationOnRobot.UsbFacingDirection.UP; //Pode mudar mais tarde

        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoFacingDirection, usbFacingDirection);

        imu.initialize(new IMU.Parameters(orientationOnRobot));
        imu.resetYaw();

        waitForStart();

        while (opModeIsActive()) {

            Forward(0.5, 0.5, 0.5, 0.5, 26.8, -1);// -1 = frente, 1 = tras
            Wait(300);
            Strafe(0.6, 0.6, 0.6, 0.6, 51.8, 1);// -1 = esquerda, 1 = direita
            Wait(300);
        }

    }
    public void Forward(double PMDF, double PMEF, double PMDT, double PMET, double distanceINCH, int direction){
        double distanceTicks = distanceINCH * ForwardTicksPerInch;

        if (MDT.getCurrentPosition() * direction  < distanceTicks){
            MDF.setPower(PMDF);
            MDT.setPower(PMDT);
            MEF.setPower(PMEF);
            MET.setPower(PMET);
        }
        else {
            MDF.setPower(0);
            MDT.setPower(0);
            MEF.setPower(0);
            MET.setPower(0);

            MDF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            MDT.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            MEF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            MET.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            telemetry.addData("Distanceticks", distanceTicks);
            telemetry.addData("AtualPosition",  MDT.getCurrentPosition());
        }
    }

    public void Strafe(double PMDF, double PMEF, double PMDT, double PMET, double distanceINCH, int direction){
        double distanceTicks = distanceINCH * StrafeTicksPerInch;

        if ((MEF.getCurrentPosition() * direction) < distanceTicks){// -1 para reverter
            MDF.setPower(PMDF);
            MDT.setPower(PMDT);
            MEF.setPower(PMEF);
            MET.setPower(PMET);
        }
        else {
            MDF.setPower(0);
            MDT.setPower(0);
            MEF.setPower(0);
            MET.setPower(0);

            MDF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            MDT.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            MEF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            MET.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            telemetry.addData("Distanceticks", distanceTicks);
            telemetry.addData("AtualPosition",  MEF.getCurrentPosition());
        }
    }
    public void Lancamento(int MiliIntake, int MiliLaunch, double targetRPM){
        targetRPM = 3800;

        lancadortune.SetMotorsRPM(3800);
        Wait(MiliLaunch);
        intakeBioBuzz.SpinAUTO(0.6);
        Wait(MiliIntake);

        intakeBioBuzz.SpinAUTO(-0.6);
        Wait(MiliIntake);

        intakeBioBuzz.StopMotor();
        lancadortune.StopMotors();
    }

    public void Wait(int milissecs){//função que implementa o tempo de espera
        try {
            Thread.sleep(milissecs);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
