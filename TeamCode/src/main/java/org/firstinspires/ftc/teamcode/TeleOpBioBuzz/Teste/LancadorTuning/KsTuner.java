package org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste.LancadorTuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Lancador;

@TeleOp
public class KsTuner extends OpMode {

    public static double kS = 0;
    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01, 0.1 };
    int incrementisIdx = 4;// esse valor será selecionado o númer que estiver na 4° posição, nesse caso o 0.001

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


        /*if (gamepad2.dpad_left){
            incrementisIdx = Math.min(incrementisIdx + 1, 6);
        } else if (gamepad2.dpad_right){
            incrementisIdx = Math.max(incrementisIdx - 1, 1);
        }*/

        double CurrentStep = increments[incrementisIdx];

        if(gamepad2.dpadUpWasPressed()) { kS += CurrentStep; }// += nesse caso é o mesmo que fazer kS = kS + CurrentStep
        if(gamepad2.dpadDownWasPressed()) { kS -= CurrentStep; }

        lancador.setMotorPower(kS);

        telemetry.addData("CurrentStep", "%.6f", CurrentStep);
        telemetry.addData("Index", incrementisIdx);
        telemetry.addData("kS", "%.6f",kS);//vai mostra 6 casas decimais
        telemetry.addData("RPM", lancador.getRPM());
        telemetry.addData("TicksperSecond", lancador.getTicksPerSecond());
        telemetry.update();
    }
}
