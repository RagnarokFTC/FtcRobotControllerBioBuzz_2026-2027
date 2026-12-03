package org.firstinspires.ftc.teamcode.Camera;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
@Autonomous
public class TestandoCam_test extends OpMode {

    private static final Logger log = LoggerFactory.getLogger(TestandoCam_test.class);
    cam_testt cam = new cam_testt();
    //int[] IDsdesejados = {38,39,40,41,42,43,44,45};

    @Override
    public void init() {
        cam.init(hardwareMap, telemetry);
    }


    @Override
    public void loop() {

        cam.update();
        AprilTagDetection id38 = cam.getTagBySpecificId(38);
        cam.displayDetectionTelementry((AprilTagSingleDetection) id38);
       // telemetry.addData("id detectado",id38.toString());


    }
}
