package L2_Elevator_Management_System;

public class InternalButton {

    LiftController liftController;


    public void pressButton(Floor floor) {
        // submit request to lift controller
        liftController.assignFloor(floor);
    }
}
