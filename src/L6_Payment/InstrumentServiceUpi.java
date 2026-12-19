package L6_Payment;

import java.util.ArrayList;
import java.util.List;

public class InstrumentServiceUpi extends InstrumentService{

    @Override
    public InstrumentDto addInstrument(InstrumentDto instrumentDto) {

        InstrumentUpi  upiInstrument = new InstrumentUpi();

        upiInstrument.setInstrumentId(instrumentId.getAndIncrement());
        upiInstrument.setUserId(instrumentDto.getUserId());
        upiInstrument.setInstrumentType(instrumentDto.getInstrumentType());

        upiInstrument.setUpiId(instrumentDto.getUpiId());

        List<Instrument> userInstrumentsList = usertoInstMap.get(instrumentDto.getUserId());

        if(userInstrumentsList == null) {
            userInstrumentsList = new ArrayList<>();
        }

        userInstrumentsList.add(upiInstrument);
        usertoInstMap.put(instrumentDto.getUserId(), userInstrumentsList);

        return convertInstrumentToInstrumentDto(upiInstrument);

    }

    @Override
    public List<InstrumentDto> getInstruments(int userId) {
        List<Instrument> userInstrumentsList = usertoInstMap.get(userId);
        if(userInstrumentsList == null) {
            return null;
        }
        List<InstrumentDto>userUpiInstruments = new ArrayList<>();
        for(Instrument inst : userInstrumentsList) {
            if(inst.getInstrumentType() == InstrumentType.UPI) {
                userUpiInstruments.add(convertInstrumentToInstrumentDto((InstrumentUpi) inst));
            }
        }

        if(userUpiInstruments.isEmpty()) {
            return null;
        }

        return  userUpiInstruments;
    }


    public InstrumentDto convertInstrumentToInstrumentDto(InstrumentUpi instrument) {

        InstrumentDto instrumentDto  = new InstrumentDto();
        instrumentDto.setInstrumentId(instrument.getInstrumentId());
        instrumentDto.setUserId(instrument.getUserId());
        instrumentDto.setUpiId(instrument.getUpiId());

        instrumentDto.setInstrumentType(instrument.getInstrumentType());

        return instrumentDto;
    }
}
