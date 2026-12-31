// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.math.geometry.Rotation2d;
import frc.robot.generated.TunerConstants;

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
public final class Constants {
  public static class OperatorConstants {
    public static final int DRIVERCONTROLLERPORT = 0;
  }

  public static final class CommandSwerveDrivetrainConstants {
    public static final double SIMLOOPPERIOD = 0.004; // 4 ms

     /* Blue alliance sees forward as 0 degrees (toward red alliance wall) */
    public static final Rotation2d BLUEALLIANCEPERSPECTIVEROTATION = Rotation2d.kZero;

    /* Red alliance sees forward as 180 degrees (toward blue alliance wall) */
    public static final Rotation2d REDALLIANCEPERSPECTIVEROTATION = Rotation2d.k180deg;

    /* Swerve requests to apply during SysId characterization */
    public static final SwerveRequest.SysIdSwerveTranslation TRANSLATIONCHARACTERIZATION = new SwerveRequest.SysIdSwerveTranslation();
    public static final SwerveRequest.SysIdSwerveSteerGains STEERCHARACTERIZATION = new SwerveRequest.SysIdSwerveSteerGains();
    public static final SwerveRequest.SysIdSwerveRotation ROTATIONCHARACTERIZATION = new SwerveRequest.SysIdSwerveRotation();
  
  
  }

  public static final class DriveTrain {
    

    public static final double MAX_SPEED = TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts
                                                                                                     // desired
    // top speed
    public static final double MAX_ANGULAR_RATE = RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation
                                                                                                  // per
    // second max angular
    // velocity
  }
}
