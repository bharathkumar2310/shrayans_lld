package L6_Payment;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class InstrumentServiceBank extends InstrumentService{


    @Override
    public InstrumentDto addInstrument(InstrumentDto instrumentDto) {
        InstrumentBank bankInstrument = new InstrumentBank();

        bankInstrument.setInstrumentId(instrumentId.getAndIncrement());
        bankInstrument.setUserId(instrumentDto.getUserId());
        bankInstrument.setInstrumentType(instrumentDto.getInstrumentType());

        if(instrumentDto.getAccountNo() == null) {
            //validation failure
        }

        if(instrumentDto.getIfscCode() == null) {
            //validation failure
        }

        bankInstrument.setAccountNo(instrumentDto.getAccountNo());
        bankInstrument.setIfscCode(instrumentDto.getIfscCode());

        List<Instrument> userInstrumentsList = usertoInstMap.get(instrumentDto.getUserId());

        if(userInstrumentsList == null) {
            userInstrumentsList = new ArrayList<>();
        }

        userInstrumentsList.add(bankInstrument);
        usertoInstMap.put(instrumentDto.getUserId(), userInstrumentsList);

        return convertInstrumentToInstrumentDto(bankInstrument);

    }

    @Override
    public List<InstrumentDto> getInstruments(int userId) {
        List<Instrument> userInstrumentsList = usertoInstMap.get(userId);
        if(userInstrumentsList == null) {
            return null;
        }
        List<InstrumentDto>userBankInstruments = new ArrayList<>();
        for(Instrument inst : userInstrumentsList) {
            if(inst.getInstrumentType() == InstrumentType.BANK) {
                userBankInstruments.add(convertInstrumentToInstrumentDto((InstrumentBank) inst));
            }
        }

        if(userBankInstruments.isEmpty()) {
            return null;
        }

        return  userBankInstruments;
    }


    public InstrumentDto convertInstrumentToInstrumentDto(InstrumentBank instrument) {

        InstrumentDto instrumentDto  = new InstrumentDto();
        instrumentDto.setInstrumentId(instrument.getInstrumentId());
        instrumentDto.setUserId(instrument.getUserId());
        instrumentDto.setAccountNo(instrument.getAccountNo());
        instrumentDto.setIfscCode(instrument.getIfscCode());
        instrumentDto.setInstrumentType(instrument.getInstrumentType());

        return instrumentDto;
    }

}
