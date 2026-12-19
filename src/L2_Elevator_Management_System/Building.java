package L2_Elevator_Management_System;

import java.util.List;

public class Building {

    List<Floor> floors;

    List<LiftController> liftControllers;


    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public void addLiftController(LiftController liftController) {
        liftControllers.add(liftController);
    }
}
