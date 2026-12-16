package org.firstinspires.ftc.teamcode.auto;

/**
 * Conversions between motor rotation (RPM / encoder ticks) and distance travelled in inches.
 * All of the drivetrain constants live here so they only need to be changed in one place.
 */
public final class DriveMath {

    /** Motor gearbox ratio (19.2 : 1). */
    public static final double GEAR_RATIO = 19.2;

    /** Encoder ticks per revolution of the motor shaft, before the gearbox. */
    public static final double ENCODER_TICKS_PER_MOTOR_REV = 28.0;

    /**
     * Wheel diameter in inches.
     * TODO: confirm against the real wheels.  96 mm (goBILDA mecanum) = 3.7795 in.
     */
    public static final double WHEEL_DIAMETER_INCHES = 96.0 / 25.4;

    public static final double WHEEL_CIRCUMFERENCE_INCHES = Math.PI * WHEEL_DIAMETER_INCHES;

    /** Encoder ticks per revolution of the wheel (after the gearbox): 28 * 19.2 = 537.6. */
    public static final double TICKS_PER_WHEEL_REV = ENCODER_TICKS_PER_MOTOR_REV * GEAR_RATIO;

    private DriveMath() {
    }

    /** Motor RPM (at the motor shaft) to wheel RPM. */
    public static double motorRpmToWheelRpm(double motorRpm) {
        return motorRpm / GEAR_RATIO;
    }

    /** Wheel RPM to motor RPM (at the motor shaft). */
    public static double wheelRpmToMotorRpm(double wheelRpm) {
        return wheelRpm * GEAR_RATIO;
    }

    /** Motor RPM to linear speed in inches per second. */
    public static double rpmToInchesPerSecond(double motorRpm) {
        return motorRpmToWheelRpm(motorRpm) * WHEEL_CIRCUMFERENCE_INCHES / 60.0;
    }

    /** Linear speed in inches per second to the motor RPM needed to achieve it. */
    public static double inchesPerSecondToRpm(double inchesPerSecond) {
        return wheelRpmToMotorRpm(inchesPerSecond * 60.0 / WHEEL_CIRCUMFERENCE_INCHES);
    }

    /** Motor revolutions (at the motor shaft) to inches travelled. */
    public static double motorRevsToInches(double motorRevs) {
        return motorRevs / GEAR_RATIO * WHEEL_CIRCUMFERENCE_INCHES;
    }

    /** Inches to motor revolutions (at the motor shaft). */
    public static double inchesToMotorRevs(double inches) {
        return inches / WHEEL_CIRCUMFERENCE_INCHES * GEAR_RATIO;
    }

    /** Inches to encoder ticks (used for RUN_TO_POSITION targets). */
    public static int inchesToTicks(double inches) {
        return (int) Math.round(inches / WHEEL_CIRCUMFERENCE_INCHES * TICKS_PER_WHEEL_REV);
    }

    /** Encoder ticks to inches. */
    public static double ticksToInches(int ticks) {
        return ticks / TICKS_PER_WHEEL_REV * WHEEL_CIRCUMFERENCE_INCHES;
    }
}
