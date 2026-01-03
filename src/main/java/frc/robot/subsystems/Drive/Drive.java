// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Drive;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.networktables.DoublePublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructPublisher;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class Drive extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  Rotation2d gyroAngle = new Rotation2d();
  Translation2d[] translations = {
    new Translation2d(0.35, 0.35),
    new Translation2d(0.35, -0.35),
    new Translation2d(-0.35, 0.35),
    new Translation2d(-0.35, -0.35)
  };
  SwerveDriveKinematics kinematics = new SwerveDriveKinematics(translations);
  SwerveModulePosition[] pos = {
    
  };
  Module motorTopLeft = new Module(DriveConstants.motor1ID);
  Module motorTopRight = new Module(DriveConstants.motor2ID);
  Module motorBottomLeft = new Module(DriveConstants.motor3ID);
  Module motorBottomRight = new Module(DriveConstants.motor4ID);

  SwerveDriveOdometry odometry = new SwerveDriveOdometry(kinematics, gyroAngle, pos);
  
  // SparkMax motorTopLeft = new SparkMax(motor1ID, MotorType.kBrushless);
  // SparkMax motorTopRight = new SparkMax(motor2ID, MotorType.kBrushless);
  // SparkMax motorBottomLeft = new SparkMax(motor3ID, MotorType.kBrushless);
  // SparkMax motorBottomRight = new SparkMax(motor4ID, MotorType.kBrushless);
  public RelativeEncoder motor1Encoder = motorTopLeft.motor.getEncoder();
  private NetworkTableInstance inst = NetworkTableInstance.getDefault();
  private NetworkTable table = inst.getTable("Table");



  private DoublePublisher posLogged = table.getDoubleTopic("Position").publish();
  private DoublePublisher velocityLogged = table.getDoubleTopic("Velocity").publish();


Pose3d pose3d = new Pose3d();
StructPublisher<Pose3d> publisher = NetworkTableInstance.getDefault()
  .getStructTopic("MyPose", Pose3d.struct).publish();

public void moveForward()
  {
    motorTopLeft.motor.set(0.5);
  }
  public void moveBackward()
  {
    motorTopLeft.motor.set(-0.5);
  }
  public void stop()
  {
    motorTopLeft.motor.set(0);
  }

  public Command moveForwardCommand(){
    return Commands.runOnce(
      (() -> moveForward())
    );
  }
  public Command moveBackwardCommand(){
    return Commands.runOnce(
      (() -> moveBackward())
    );
  }










  /**
   * Example command factory method.
   *
   * @return a command
   */
  // public Command exampleMethodCommand() {
  //   // Inline construction of command goes here.
  //   // Subsystem::RunOnce implicitly requires `this` subsystem.
  //   return runOnce(
  //       () -> {
  //         /* one-time action goes here */
  //       });
  //}

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    posLogged.set(motor1Encoder.getVelocity());
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
