package org.firstinspires.ftc.teamcode.Autonomous.Comp1PedroAutos;

import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;

import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Autonomous
public class PedroPathing2 extends OpMode {

    private Follower follower; //Creates a Follower object which actually does the driving
    private final PoseFactory settings = PoseFactory.degrees(); //Sets the heading value in the poses to degrees

    private final Pose startPose = settings.of(8.75, 135.25, 0);//Pose is relative to the corner on the red wall furthest from the parking zone
    private final Pose park = settings.of(8.75, 123, 0);
    private Path park() {
        return line(startPose, park).linear(startPose, park).with(Constants.foresightConfig.maxPathSpeed.at(1.0)); //Creates a line and a linear drive path
    }

    @Override
    public void init() {
        Scheduler.reset();  //clear leftover commands from the last run
        follower = Constants.create(hardwareMap); //Gives the follower objects the motors it needs
        follower.setPose(startPose); //Gives the follower the starting position
    }

    @Override
    public void start() {
        schedule(follow(follower, park())); //Creates an instruction to drive
    }

    @Override
    public void loop() {
        follower.update(); //Updates the drive position?
        Scheduler.execute(); //Executes the drive
    }
}
