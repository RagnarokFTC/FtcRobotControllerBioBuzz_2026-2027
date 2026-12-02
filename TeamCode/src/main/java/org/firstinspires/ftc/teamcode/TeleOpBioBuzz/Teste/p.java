package org.firstinspires.ftc.teamcode.TeleOpBioBuzz.Teste;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
@Disabled
@TeleOp(name = "P", group = "OpMode")
public class p  extends OpMode {


   private DcMotor tung;


    private HardwareMap hardwareMap;


    private Gamepad gamepad1;

    @Override
    public void init() {

     tung = hardwareMap.get(DcMotor.class, "tim" );

     tung.setDirection(DcMotor.Direction.FORWARD);

     tung.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);





    }

    @Override
    public void loop() {

  if (gamepad1.right_trigger_pressed)
        tung.setPower(1);


   else
       tung.setPower(0);









    }
}