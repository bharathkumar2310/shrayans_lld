package L6_Payment;

public class PaymentApp {


    public static void main(String[] args) {

        private UserController userController = new UserController();


        UserDto userDto = new UserDto("loosu" , "loosu@gmail.com");
        userController.addUser(userDto);
        userController.getUser(1);

    }
}
