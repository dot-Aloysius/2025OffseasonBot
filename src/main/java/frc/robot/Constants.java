package frc.robot;

public class Constants {
	public class VisionConstants {
		public static final String LimelightName = "limelight";
		public static final double maxUsableRange = 4.0;

		// limelight location
		// forward = 0.020m
		// left = 0.000m
		// top = 0.654m
		// pitch = 12deg

		public static double calcStdDev(double metersFromTarget) {
			return 0.08 * Math.pow(metersFromTarget, 2);
		}
	}

}
