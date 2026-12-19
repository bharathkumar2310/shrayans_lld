package L6_Payment;

import java.util.ArrayList;
import java.util.List;

public class InstrumentController {

    private InstrumentServiceFactory instrumentServiceFactory = new InstrumentServiceFactory();


    public InstrumentDto addInstrument(InstrumentDto instrumentDto) {
        InstrumentService instrumentService = instrumentServiceFactory.getInstrumentService(instrumentDto.getInstrumentType());
        return instrumentService.addInstrument(instrumentDto);
    }

    public List<InstrumentDto> getInstruments(int userId) {
        List<InstrumentDto> userInstrumentsList = new ArrayList<>();

        InstrumentService cardInstrumentService = instrumentServiceFactory.getInstrumentService(InstrumentType.CARD);
        userInstrumentsList.addAll(cardInstrumentService.getInstruments(userId));


        InstrumentService bankInstrumentService = instrumentServiceFactory.getInstrumentService(InstrumentType.BANK);
        userInstrumentsList.addAll(bankInstrumentService.getInstruments(userId));

        InstrumentService upiInstrumentService = instrumentServiceFactory.getInstrumentService(InstrumentType.UPI);
        userInstrumentsList.addAll(upiInstrumentService.getInstruments(userId));

        return userInstrumentsList;

    }


    public InstrumentDto getInstrumentById(int userId, int instrumentId) {

        List<InstrumentDto> userInstrumentsList = getInstruments(userId);
        for(InstrumentDto instrumentDto : userInstrumentsList) {
            if(instrumentDto.getInstrumentId() == instrumentId) {
                return instrumentDto;
            }
        }
        return null;
    }

}
