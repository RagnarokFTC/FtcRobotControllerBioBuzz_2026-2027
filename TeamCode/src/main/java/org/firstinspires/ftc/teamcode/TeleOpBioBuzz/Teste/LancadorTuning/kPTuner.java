package org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste.LancadorTuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class kPTuner extends OpMode {
    public static double kV = 0.01; // valor obtido: 0.000145
    public double kS = 0.19;//0.18;

    public double kP = 0.0;
    public double GoalRPM = 3800;
    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01, 0.1 };
    int incrementisIdx = 2;// esse valor será selecionado o númer que estiver na 4° posição, nesse caso o 0.001

    LancadorTune lancador = new LancadorTune();

    @Override
    public void init() {

        lancador.init(hardwareMap);
    }

    @Override
    public void loop() {

        if(gamepad2.dpadRightWasPressed() && incrementisIdx < 5){
            incrementisIdx++; //aumenta um do int
        } else if (gamepad2.dpadLeftWasPressed() && incrementisIdx > 0) {
            incrementisIdx--; // tira um do int
        }

        if(gamepad2.a){
            GoalRPM = 3800;
        }
        else if (gamepad2.b){
            GoalRPM = 1900;
        }
        /*if (gamepad2.dpad_left){
            incrementisIdx = Math.min(incrementisIdx + 1, 6);
        } else if (gamepad2.dpad_right){
            incrementisIdx = Math.max(incrementisIdx - 1, 1);
        }*/

        double CurrentStep = increments[incrementisIdx];

        //mudando kP
        if(gamepad2.dpadUpWasPressed()) { kP += CurrentStep; }// += nesse caso é o mesmo que fazer kS = kS + CurrentStep
        if(gamepad2.dpadDownWasPressed()) { kP -= CurrentStep; }

        double feedForward = (kV * GoalRPM) + kS;
        double error = GoalRPM - lancador.getRPM();
        double feedBack = error * kP;


        lancador.setMotorPower(feedForward + feedBack);

        telemetry.addData("CurrentStep", "%.6f", CurrentStep);
        telemetry.addData("Index", incrementisIdx);
        telemetry.addData("kP", "%.6f", kP);//vai mostra 6 casas decimais
        telemetry.addData("Error", error);
        telemetry.addData("RPM", lancador.getRPM());
        telemetry.addData("TicksperSecond", lancador.getTicksPerSecond());
        telemetry.update();
    }
}
