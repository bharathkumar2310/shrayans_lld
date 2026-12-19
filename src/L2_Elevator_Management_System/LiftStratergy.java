package L2_Elevator_Management_System;

import java.util.List;

public interface LiftStratergy {

    LiftController assignLift(List<LiftController> liftControllers, ExternalButton externalButton, Floor floor);
}
