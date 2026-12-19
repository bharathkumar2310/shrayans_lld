package L6_Payment;

public class InstrumentBank extends Instrument{

    private String accountNo;
    private  String ifscCode;

    public String getAccountNo() {

        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }
}
