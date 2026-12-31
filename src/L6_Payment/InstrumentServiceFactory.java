package L6_Payment;

public class InstrumentServiceFactory {
    private static final InstrumentService cardInstrumentService = new InstrumentServiceCard();

    private static final InstrumentService bankInstrumentService = new InstrumentServiceBank();

    private static final InstrumentService upiInstrumentService = new InstrumentServiceUpi();


    public InstrumentService getInstrumentService(InstrumentType instrumentType) {


        if(instrumentType == InstrumentType.UPI) {
            return upiInstrumentService;
        }
        else if(instrumentType == InstrumentType.CARD) {
            return cardInstrumentService;
        }
        else if(instrumentType == InstrumentType.BANK) {
            return bankInstrumentService;
        }
        else {
            throw new RuntimeException("Select a valid payment Type");
        }
    }
}
