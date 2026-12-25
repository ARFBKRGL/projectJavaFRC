package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.MotorCalistirCommand;
import frc.robot.subsystems.MotorSubsystem;

public class RobotContainer {
    private final MotorSubsystem motorSubsystem = new MotorSubsystem();
    private final CommandXboxController kumanda = new CommandXboxController(1);

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
       
        kumanda.a().whileTrue(new MotorCalistirCommand(motorSubsystem));
    }

    public Command getAutonomousCommand() {
        return Commands.run(() -> motorSubsystem.motoruCalistir(0.8), motorSubsystem)
                .withTimeout(3.0)
                .finallyDo(() -> motorSubsystem.motoruCalistir(0.0));
    }
}
