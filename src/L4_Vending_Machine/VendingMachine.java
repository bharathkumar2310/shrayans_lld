package L4_Vending_Machine;

import java.util.List;

public class VendingMachine {

    VendingMachineState currentState;
    Inventory inventory;
    List<Coins> insertedCoins;



    public VendingMachine() {
        currentState = new IdleState();
    }

    public void setCurrentState(VendingMachineState state) {
        this.currentState = state;
    }

    public void insertCoin(Coins coin) {
        currentState.insertCoin(this, coin);
    }

    public void clickOnChooseProductButton() {
        currentState.clickOnChooseProductButton(this);
    }


    public void chooseProduct(int productId) {
        currentState.chooseProduct(this, productId);
    }

    public void dispenseProduct() {
        currentState.dispenseProduct(this);
    }

    public void returnChange(int amount) {
        currentState.returnChange(amount);
    }


    public void refund() {
        currentState.refund(this);
    }


    public VendingMachineState getCurrentState() {
        return currentState;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public List<Coins> getInsertedCoins() {
        return insertedCoins;
    }

    public void setInsertedCoins(List<Coins> insertedCoins) {
        this.insertedCoins = insertedCoins;
    }
}
