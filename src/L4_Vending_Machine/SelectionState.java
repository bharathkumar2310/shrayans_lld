package L4_Vending_Machine;

import java.util.List;

public class SelectionState extends  VendingMachineState {

    public SelectionState() {
        System.out.println("Vending Machine is in selection state");
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int productId) {

        Inventory inventory = vendingMachine.getInventory();
        List<Product> productList = inventory.getProducts();
        Product prod = null;

        for(int i=0; i<productList.size(); i++) {
            if(productList.get(i).getId() == productId) {
                prod = productList.get(i);
            }
        }


        if(prod == null) {
            refund(vendingMachine);
            vendingMachine.setCurrentState(new IdleState());
            throw new RuntimeException("Product Out of Stock");
        }

        List<Coins> coinsList = vendingMachine.getInsertedCoins();
        int paidByPerson = 0;

        for(Coins coin : coinsList) {
            paidByPerson += coin.value;
        }

        if(paidByPerson < prod.getPrice()) {
            refund(vendingMachine);
            vendingMachine.setCurrentState(new IdleState());
            throw new RuntimeException("Product Cost is more");
        } else if(paidByPerson > prod.getPrice()) {
            returnChange(paidByPerson - prod.getPrice());
        }


        productList.remove(prod);
        vendingMachine.setCurrentState(new DispenseState());




    }

    @Override
    public void refund(VendingMachine vendingMachine) {
        super.refund(vendingMachine);
    }

    @Override
    public void returnChange(int amount) {
        throw new UnsupportedOperationException();
    }

}
