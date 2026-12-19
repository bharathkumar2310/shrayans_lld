package L6_Payment;

public class UserController {

    UserService userService = new UserService();

    public UserDto addUser(UserDto userDto) {
        return  userService.addUser(userDto);
    }

    public UserDto getUser(int userId) {
        return userService.getUser(userId);
    }


}
