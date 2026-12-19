package L4_Vending_Machine;

public enum Coins {


    FIVE_RUPEE(5),
    TEN_RUPEE(10),
    TWENTY_RUPEE(20);


    int value;

    Coins(int value) {
        this.value = value;
    }
}
