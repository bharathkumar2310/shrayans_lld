package L6_Payment;

public class TransactionDto {

    private int transactionId;

    private int senderId;
    private int receiverId;

    private double amount;

    TransactionStatus transactionStatus;

    private int senderInstrumentId;

    private int receiverInstrumentId;

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getSenderId() {
        return senderId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public int getSenderInstrumentId() {
        return senderInstrumentId;
    }

    public void setSenderInstrumentId(int senderInstrumentId) {
        this.senderInstrumentId = senderInstrumentId;
    }

    public int getReceiverInstrumentId() {
        return receiverInstrumentId;
    }

    public void setReceiverInstrumentId(int receiverInstrumentId) {
        this.receiverInstrumentId = receiverInstrumentId;
    }
}
