package frc.robot.subsystems.Drive;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class Module {
    SparkMax motor;
    public Module(int ID){
        motor = new SparkMax(ID, MotorType.kBrushless);
    }

    public void runMotor(SparkMax motor, double speed){
        motor.set(speed);
    }

}
