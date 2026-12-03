package org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste.LancadorTuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public class ExecucaoLancador extends OpMode {

    LancadorTune lancadorTune = new LancadorTune();

    public double GoalRPM = 3800;
    double GetRPM = lancadorTune.getRPM();

    @Override
    public void init() {
        lancadorTune.init(hardwareMap);


    }

    @Override
    public void loop() {
        Rotacao();
    }
    public void Rotacao(){
        if (gamepad2.right_trigger > 0.1){
            lancadorTune.SetMotorsRPM(GoalRPM);
        }
        else {
            lancadorTune.StopMotors();
        }
    }
    public void Telemetria(){

        telemetry.addData("RPM atual", GetRPM);
        telemetry.addData("RPM desejado", GoalRPM);
    }
}
