package L6_Payment;

public class PaymentApp {


    public static void main(String[] args) {

         UserController userController = new UserController();
         InstrumentController instrumentController = new InstrumentController();


        UserDto loosu = new UserDto("loosu" , "loosu@gmail.com");
        userController.addUser(loosu);
        userController.getUser(1);

        UserDto mental = new UserDto("mental" , "mental@gmail.com");
        userController.addUser(mental);
        userController.getUser(1);


        InstrumentDto loosuCardInstrument = new InstrumentDto();
        loosuCardInstrument.setCardNo("12345");
        loosuCardInstrument.setCvvNo("123");
        loosuCardInstrument.setInstrumentType(InstrumentType.CARD);
        loosuCardInstrument.setUserId(loosu.getUserId());

        loosuCardInstrument = instrumentController.addInstrument(loosuCardInstrument);

        System.out.println("Card Instrument Created For loosu" + loosuCardInstrument.getInstrumentId());


        InstrumentDto mentalCardInstrument = new InstrumentDto();
        mentalCardInstrument.setCardNo("67890");
        mentalCardInstrument.setCvvNo("678");
        mentalCardInstrument.setInstrumentType(InstrumentType.CARD);
        mentalCardInstrument.setUserId(mental.getUserId());

        mentalCardInstrument = instrumentController.addInstrument(mentalCardInstrument);

        System.out.println("Card Instrument Created For mental" + mentalCardInstrument.getInstrumentId());



        InstrumentDto loosuBankInstrument = new InstrumentDto();
        loosuBankInstrument.setAccountNo("123456789");
        loosuBankInstrument.setIfscCode("ABC123");
        loosuBankInstrument.setUserId(loosu.getUserId());
        loosuBankInstrument.setInstrumentType(InstrumentType.BANK);

        loosuBankInstrument = instrumentController.addInstrument(loosuBankInstrument);

        System.out.println("Bank Instrument Created For loosu" + loosuBankInstrument.getInstrumentId());



        InstrumentDto mentalBankInstrument = new InstrumentDto();
        mentalBankInstrument.setAccountNo("123456789");
        mentalBankInstrument.setIfscCode("ABC123");
        mentalBankInstrument.setUserId(loosu.getUserId());
        mentalBankInstrument.setInstrumentType(InstrumentType.BANK);

        mentalBankInstrument = instrumentController.addInstrument(mentalBankInstrument);

        System.out.println("Bank Instrument Created For mental" + mentalBankInstrument.getInstrumentId());







    }
}
