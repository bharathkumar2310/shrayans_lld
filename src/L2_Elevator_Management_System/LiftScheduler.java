package L2_Elevator_Management_System;

import java.util.List;

public class LiftScheduler {

    LiftStratergy liftStratergy;
    List<LiftController> controllerList;


    public LiftController getLiftController(ExternalButton externalButton, Floor floor) {
        return liftStratergy.assignLift(controllerList, externalButton, floor);
    }
}
