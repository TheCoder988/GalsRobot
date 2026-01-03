package frc.robot.subsystems.Elevator;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.networktables.DoublePublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;

public class Elevator extends SubsystemBase{
    //Logging
    private NetworkTableInstance inst = NetworkTableInstance.getDefault();
    private NetworkTable table = inst.getTable("Table");
    private DoublePublisher posLogged = table.getDoubleTopic("Position").publish();
    private DoublePublisher velocityLogged = table.getDoubleTopic("Velocity").publish();

    final int elevatorMotorID = 5;
    SparkMax elevatorMotor = new SparkMax(elevatorMotorID,MotorType.kBrushless);
    public RelativeEncoder encoder = elevatorMotor.getEncoder();
    final double motorCircumference = 0.5;
    final double gearRatio = 3.5;
    final double kP = 0.5;
    final double kS = 1;
    final double kG = 2;
    final double kV = 3;
    PIDController pid = new PIDController(kP, 0.0, 0.0);
    ElevatorFeedforward elevatorFeedforward = new ElevatorFeedforward(kS, kG, kV);
    

    public Elevator(){
        pid.setTolerance(0.05);
    }

    public double rotationsToMeters(double rotaions){
        return rotaions * motorCircumference;
    }
    public double velocityToMetersPerSec(){
        return rotationsToMeters(encoder.getVelocity())/60;
    }

    public double getPositionMeters()
    {
       return rotationsToMeters(encoder.getPosition());
    }
    
    
    public void elevatorGoUp(double goalPosition)
    {
        if (!pid.atSetpoint()){
            elevatorMotor.setVoltage(
                pid.calculate(getPositionMeters(), goalPosition) * 12
                + elevatorFeedforward.calculate(velocityToMetersPerSec()));
        }
        else {
            elevatorMotor.set(0);
        }
        
    }

    public Command elevatorGoUpCommand()
    {
        return Commands.run(
            (() -> elevatorGoUp(5))
        );
    }

    @Override
    public void periodic() {
      // This method will be called once per scheduler run
      posLogged.set(encoder.getVelocity());
      velocityLogged.set(getPositionMeters());
      inst.startServer();
    }
}   