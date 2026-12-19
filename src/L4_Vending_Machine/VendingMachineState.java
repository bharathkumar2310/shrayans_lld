package L4_Vending_Machine;

public abstract class VendingMachineState {


    public void insertCoin(VendingMachine vendingMachine, Coins coin) {
        throw new UnsupportedOperationException();
    }

    public void clickOnChooseProductButton(VendingMachine vendingMachine) {
        throw new UnsupportedOperationException();
    }

    public void chooseProduct(VendingMachine vendingMachine, int productId) {
        throw new UnsupportedOperationException();
    }


    public void dispenseProduct(VendingMachine vendingMachine) {
        throw new UnsupportedOperationException();
    }

    public void returnChange(int amount) {
        throw new UnsupportedOperationException();
    }


    public void refund(VendingMachine vendingMachine) {
        throw new UnsupportedOperationException();
    }


    public void updateInventory(VendingMachine vendingMachine, Product product, int quantity) {
        throw new UnsupportedOperationException();
    }



}
