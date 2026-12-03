package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Barreira;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.IntakeBioBuzz;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Lancador;
import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste.LancadorTuning.LancadorTune;

public class AutonomosRACA extends LinearOpMode {

    LancadorTune lancador = new LancadorTune();
    Barreira barreira = new Barreira();
    private IntakeBioBuzz intakeBioBuzz;


    private DcMotor MDT, MDF, MET, MEF;

    private IMU imu;

    double ForwardTicksPerInch = 1.0 /0.002971975608700943;
    double StrafeTicksPerInch = 1.0/0.0030877067715952868;

    @Override
    public void runOpMode() {

        lancador.init(hardwareMap);
        barreira.init(hardwareMap, gamepad2);
        intakeBioBuzz = new IntakeBioBuzz(hardwareMap, gamepad2);

        MEF = hardwareMap.get(DcMotor .class, "LeftDriveUp");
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



        imu = hardwareMap.get(IMU .class, "imu");

        //Direção do ControlHub, ficar atento a isso
        RevHubOrientationOnRobot.LogoFacingDirection logoFacingDirection = RevHubOrientationOnRobot.LogoFacingDirection.LEFT;
        RevHubOrientationOnRobot.UsbFacingDirection usbFacingDirection = RevHubOrientationOnRobot.UsbFacingDirection.UP; //Pode mudar mais tarde

        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoFacingDirection, usbFacingDirection);

        imu.initialize(new IMU.Parameters(orientationOnRobot));
        imu.resetYaw();



        waitForStart();

        while (opModeIsActive()){

            Lancamento(1000, 2000);
            Forward(1,1,1,1, 26.8);
            Strafe(-1,1,1,-1,51.9 );
        }

    }
    public void Lancamento(int MiliIntake, int MiliLaunch){
        double targetRPM = 3800;

        intakeBioBuzz.SpinAUTO(0.6);
        Wait(MiliIntake);
        lancador.SetMotorsRPM(3800);
        Wait(MiliLaunch);

        intakeBioBuzz.StopMotor();
        lancador.StopMotors();
    }
    public void Forward(double PMDF, double PMEF, double PMDT, double PMET, double distanceINCH){
        double distanceTicks = distanceINCH * ForwardTicksPerInch;

        if (MDT.getCurrentPosition() < distanceTicks){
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
        }
    }

    public void Strafe(double PMDF, double PMEF, double PMDT, double PMET, double distanceINCH){
        double distanceTicks = distanceINCH * StrafeTicksPerInch;

        if ((MEF.getCurrentPosition() * -1) < distanceTicks){// -1 para reverter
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
