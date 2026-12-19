package L6_Payment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class InstrumentService {

    public Map<Integer, List<Instrument>> usertoInstMap = new HashMap<>();

    public static final AtomicInteger instrumentId = new AtomicInteger(1);


    public abstract InstrumentDto addInstrument(InstrumentDto instrumentDto);

    public abstract List<InstrumentDto> getInstruments(int userId);
}
