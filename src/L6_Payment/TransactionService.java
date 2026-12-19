package L6_Payment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class TransactionService {

    private final Map<Integer, List<Transaction>> userToTransactionMap = new HashMap<>();

    private final AtomicInteger transactionId = new AtomicInteger(1);

    private final InstrumentController instrumentController = new InstrumentController();

    private final Processor processor = new Processor();

    public List<TransactionDto> getAllTrnasactionsForUser(int userId) {
        List<Transaction> transactions = userToTransactionMap.get(userId);
        List<TransactionDto> userTransactions = new ArrayList<>();
        if(transactions == null) {
            return null;
        }
        for(Transaction trans : transactions) {
            userTransactions.add(convertTransactionToTransactionDto(trans));
        }

        return userTransactions;
    }


    public TransactionDto convertTransactionToTransactionDto(Transaction trans) {
        TransactionDto transactionDto = new TransactionDto();
        transactionDto.setTransactionId(trans.getTransactionId());
        transactionDto.setAmount(trans.getAmount());
        transactionDto.setSenderId(trans.getSenderId());
        transactionDto.setReceiverId(trans.getReceiverId());
        transactionDto.setSenderInstrumentId(trans.getSenderInstrumentId());
        transactionDto.setReceiverInstrumentId(trans.getReceiverInstrumentId());
        transactionDto.setTransactionStatus(trans.getTransactionStatus());

        return transactionDto;

    }


    public TransactionDto makePayment(TransactionDto transactionDto) {


        InstrumentDto senderInstrumentDto =  instrumentController.getInstrumentById(transactionDto.getSenderId(), transactionDto.getSenderInstrumentId());
        InstrumentDto receiverInstrumentDto =  instrumentController.getInstrumentById(transactionDto.getReceiverId(), transactionDto.getReceiverInstrumentId());
        boolean isSuccess = processor.processPayment(senderInstrumentDto, receiverInstrumentDto);
        Transaction transaction = new Transaction();
        transaction.setTransactionId(transactionId.getAndIncrement());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setSenderId(transactionDto.getSenderId());
        transaction.setReceiverId(transactionDto.getReceiverId());
        transaction.setReceiverInstrumentId(transactionDto.getReceiverInstrumentId());
        transaction.setSenderInstrumentId(transactionDto.getSenderInstrumentId());

        if(isSuccess) {
            transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        } else {
            transaction.setTransactionStatus(TransactionStatus.FAILED);

        }

        List<Transaction> senderTransactions = userToTransactionMap.get(transaction.getSenderId());
        if(senderTransactions == null) {
            senderTransactions = new ArrayList<>();
        }

        senderTransactions.add(transaction);
        userToTransactionMap.put(transaction.getSenderId(), senderTransactions);


        List<Transaction> receiverTransactions = userToTransactionMap.get(transaction.getReceiverId());
        if(receiverTransactions == null) {
            receiverTransactions = new ArrayList<>();
        }

        receiverTransactions.add(transaction);
        userToTransactionMap.put(transaction.getReceiverId(), receiverTransactions);

        return convertTransactionToTransactionDto(transaction);
    }

}
