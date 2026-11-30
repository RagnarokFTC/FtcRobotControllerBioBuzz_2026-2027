package org.firstinspires.ftc.teamcode.Camera;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;
import java.util.List;

public class cam_testt {


    private AprilTagProcessor processor;


    private VisionPortal visionprotal;


private List<AprilTagDetection> detectedtag = new ArrayList<>();

private Telemetry telematry;

public void init(HardwareMap hwMap,Telemetry telematry ) {

    this.telematry = telematry;

    processor = new AprilTagProcessor.Builder()
            .setDrawTagID(true)
            .setDrawTagOutline(true)
            .setDrawAxes(true)
            .setDrawCubeProjection(true)
            .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
            .build();

    VisionPortal.Builder builder = new VisionPortal.Builder();
    builder.setCamera(hwMap.get(WebcamName.class, "Webcam Logi"));

    builder.setCameraResolution(new Size(640, 480));

    builder.addProcessor(processor);

    visionprotal = builder.build();

}

 public void update (){

   detectedtag = processor.getDetections();


 }

    public List<AprilTagDetection> getDetectedtag() {
        return detectedtag;

    }


    public void displayDetectionTelementry(AprilTagSingleDetection detectedId) {
        if (detectedId == null) {
            return;
        }
        if (detectedId.metadata != null) {
            telematry.addLine(String.format("\n==== (ID %d) %s", detectedId.id, detectedId.metadata.name));
            telematry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detectedId.ftcPose.x, detectedId.ftcPose.y, detectedId.ftcPose.z));
            telematry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detectedId.ftcPose.pitch, detectedId.ftcPose.roll, detectedId.ftcPose.yaw));
            telematry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detectedId.ftcPose.range, detectedId.ftcPose.bearing, detectedId.ftcPose.elevation));
        } else {
            telematry.addLine(String.format("\n==== (ID %d) Unknown", detectedId.id));
            telematry.addLine(String.format("Center %6.0f %6.0f   (pixels)", detectedId.center.x, detectedId.center.y));
        }
    }
    public AprilTagDetection getTagBySpecificId(int id) {
            for (AprilTagDetection detection : detectedtag) {
                AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;
                if (singleDet.id == id){

                 return detection;

                }
            }
            return null;
    }
    public void stop(){
 if ( visionprotal !=null){
    visionprotal.close();}
    }
}
