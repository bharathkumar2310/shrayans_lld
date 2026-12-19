package L6_Payment;

import java.util.ArrayList;
import java.util.List;

public class InstrumentServiceCard extends InstrumentService{



    @Override
    public InstrumentDto addInstrument(InstrumentDto instrumentDto) {

        InstrumentCard  cardInstrument = new InstrumentCard();

        cardInstrument.setInstrumentId(instrumentId.getAndIncrement());
        cardInstrument.setUserId(instrumentDto.getUserId());
        cardInstrument.setInstrumentType(instrumentDto.getInstrumentType());

        cardInstrument.setCardNo(instrumentDto.getCardNo());
        cardInstrument.setCvvNo(instrumentDto.getCvvNo());

        List<Instrument> userInstrumentsList = usertoInstMap.get(instrumentDto.getUserId());

        if(userInstrumentsList == null) {
            userInstrumentsList = new ArrayList<>();
        }

        userInstrumentsList.add(cardInstrument);
        usertoInstMap.put(instrumentDto.getUserId(), userInstrumentsList);

        return convertInstrumentToInstrumentDto(cardInstrument);

    }

    @Override
    public List<InstrumentDto> getInstruments(int userId) {
        List<Instrument> userInstrumentsList = usertoInstMap.get(userId);
        if(userInstrumentsList == null) {
            return null;
        }
        List<InstrumentDto>userCardInstruments = new ArrayList<>();
        for(Instrument inst : userInstrumentsList) {
            if(inst.getInstrumentType() == InstrumentType.CARD) {
                userCardInstruments.add(convertInstrumentToInstrumentDto((InstrumentCard) inst));
            }
        }

        if(userCardInstruments.isEmpty()) {
            return null;
        }

        return  userCardInstruments;
    }


    public InstrumentDto convertInstrumentToInstrumentDto(InstrumentCard instrument) {

        InstrumentDto instrumentDto  = new InstrumentDto();
        instrumentDto.setInstrumentId(instrument.getInstrumentId());
        instrumentDto.setUserId(instrument.getUserId());
         instrumentDto.setCvvNo(instrument.getCvvNo());
         instrumentDto.setCardNo(instrument.getCardNo());
        instrumentDto.setInstrumentType(instrument.getInstrumentType());

        return instrumentDto;
    }
}
