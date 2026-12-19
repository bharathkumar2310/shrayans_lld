package L4_Vending_Machine;

public class HasMoneyState extends VendingMachineState {

    public HasMoneyState() {
        System.out.println("Vending Machine is in Has Money State");
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coins coin) {
        vendingMachine.getInsertedCoins().add(coin);
    }

    @Override
    public void clickOnChooseProductButton(VendingMachine vendingMachine) {
        vendingMachine.setCurrentState(new SelectionState());
    }

    @Override
    public void refund(VendingMachine vendingMachine) {
        super.refund(vendingMachine);
    }
}
