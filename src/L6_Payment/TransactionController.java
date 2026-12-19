package L6_Payment;

import java.util.List;

public class TransactionController {

    private final TransactionService transactionService = new TransactionService();

    public TransactionDto makePayment(TransactionDto transactionDto) {
        return transactionService.makePayment(transactionDto);
    }

    public List<TransactionDto> getAllTransactionsForUser( int userId) {
        return transactionService.getAllTrnasactionsForUser(userId);
    }


}
