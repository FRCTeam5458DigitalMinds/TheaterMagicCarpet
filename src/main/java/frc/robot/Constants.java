// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean
 * constants. This class should not be used for any other purpose. All constants
 * should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */

// Xbox controller dashboard port assignment.
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  // PWM port assignments.
  public static final int LEFT_SIDE_FRONT = 1;
  public static final int RIGHT_SIDE_FRONT = 2;
  public static final int LEFT_SIDE_BACK = 3;
  public static final int RIGHT_SIDE_BACK = 4;

  // Controller button assignment.
  public static final int XBOX_LEFT_Y_AXIS = 1;
  public static final int XBOX_LEFT_X_AXIS = 0;

  // Speed controllers for fine tuning drivetrain.
  public static final double DRIVETRAINSPEED = 0.45;
  public static final double DRIVE_FORWARD_TIME = 5.0;
  public static final double AUTONOMOUS_SPEED = 0.7;
  public static final int JOYSTICK_NUMBER = 0;
  // public static final double speed = 1.0;

}