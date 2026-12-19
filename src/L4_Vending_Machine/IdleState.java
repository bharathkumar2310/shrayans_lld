package L4_Vending_Machine;

import java.util.List;

public class IdleState extends  VendingMachineState {


    public IdleState() {
        System.out.println("Vending Machine is in Idle State");
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coins coin) {
        vendingMachine.getInsertedCoins().add(coin);
        vendingMachine.setCurrentState(new HasMoneyState());

    }

    @Override
    public void updateInventory(VendingMachine vendingMachine, Product product, int quantity) {
        super.updateInventory(vendingMachine, product, quantity);
    }
}
