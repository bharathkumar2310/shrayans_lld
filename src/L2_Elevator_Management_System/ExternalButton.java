package L2_Elevator_Management_System;

public class ExternalButton {

    ExternalButtonType externalButtonType;
    ExternalDispatcher externalDispatcher;

    public void pressButton(Floor floor) {
        // submit request to external dispatcher
        externalDispatcher.submitExternalRequest(this, floor);
    }
}
