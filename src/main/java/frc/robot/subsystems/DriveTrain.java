// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class DriveTrain extends SubsystemBase {

  private SparkMax leftSideFront;
  private SparkMax rightSideFront;
  private SparkMax leftSideBack;
  private SparkMax rightSideBack;

  DifferentialDrive drive;

  // Creates a new DriveTrain.

  public DriveTrain() {

    leftSideFront = new SparkMax(Constants.LEFT_SIDE_FRONT, MotorType.kBrushless);
    leftSideFront.setInverted(true);
    leftSideBack = new SparkMax(Constants.LEFT_SIDE_BACK, MotorType.kBrushless);
    leftSideBack.setInverted(true);

    rightSideFront = new SparkMax(Constants.RIGHT_SIDE_FRONT, MotorType.kBrushless);
    rightSideFront.setInverted(false);
    rightSideBack = new SparkMax(Constants.RIGHT_SIDE_BACK, MotorType.kBrushless);
    rightSideBack.setInverted(false);

    // Configure followers

    SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();
    leftFollowerConfig.follow(leftSideFront);
    leftSideBack.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();
    rightFollowerConfig.follow(rightSideFront);
    rightSideBack.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // SparkMaxConfig followerLeftConfig = new SparkMaxConfig(); //Create config
    // object to follow

    // followerLeftConfig.follow(leftSideFront); //Set to follow the leaader

    // leftSideBack.configure(followerLeftConfig,
    // SparkMax.ResetMode.kResetSafeParameters,
    // SparkMax.PersistMode.kPersistParameters);

    // SparkMaxConfig followerRightConfig = new SparkMaxConfig(); //Create config
    // object to follow

    // followerRightConfig.follow(rightSideFront); //Set to follow the leaader

    // rightSideBack.configure(followerRightConfig,
    // SparkMax.ResetMode.kResetSafeParameters,
    // SparkMax.PersistMode.kPersistParameters);

    // leftSideBack.follow(leftSideFront);
    // rightSideBack.follow(rightSideFront);

    drive = new DifferentialDrive(leftSideFront, rightSideFront);

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

  }

  public void driveWithJoysticks(XboxController controller, double speed) {

    drive.arcadeDrive(controller.getRawAxis(Constants.XBOX_LEFT_Y_AXIS) * speed,
        controller.getRawAxis(Constants.XBOX_LEFT_X_AXIS) * speed);
  }

  public void driveForward(double speed) {

    drive.tankDrive(speed, speed, false);

  }

  public void stop() {

    drive.stopMotor();
  }

}
