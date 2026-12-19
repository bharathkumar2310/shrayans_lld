package L2_Elevator_Management_System;

import java.util.List;

public class Floor {

    Integer floorId;

    ExternalButton upButton;
    ExternalButton downButton;


    public void pressUpButton() {
        upButton.pressButton(this);
    }

    public void pressDownButton() {
        downButton.pressButton(this);
    }

}
