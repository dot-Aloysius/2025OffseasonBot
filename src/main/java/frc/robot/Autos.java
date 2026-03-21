import choreo.auto.AutoFactory;
import frc.robot.subsystems.Swerve;

public class Autos {
    private AutoFactory factory;

    public void Autos(Swerve swerve) {
        factory = new AutoFactory(
            swerve::getPose,
            swerve::resetPose, 
            swerve.followChoreoPath(), 
            true, 
            swerve);
    }
}
