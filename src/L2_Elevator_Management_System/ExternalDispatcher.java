package L2_Elevator_Management_System;

public class ExternalDispatcher {

    LiftScheduler scheduler;

   public void submitExternalRequest(ExternalButton externalButton, Floor floor) {
       LiftController liftController = scheduler.getLiftController(externalButton, floor);
       liftController.assignFloor(floor);
    }
}
