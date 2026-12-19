package L6_Payment;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class UserService {

    private List<User> usersList = new ArrayList<>();
    private static final AtomicInteger userId = new AtomicInteger(1);

    public UserDto addUser(UserDto userDto) {

        // need some Validations

        User userObj = new User();
        userObj.setUserId(userId.getAndIncrement());
        userObj.setEmail(userDto.getEmail());
        userObj.setName(userDto.getName());

        usersList.add(userObj);

        return convertUserObjToUserDto(userObj);


    }

    public UserDto getUser(int userId) {
        for(User userObj : usersList) {
            if(userObj.getUserId() == userId) {
                UserDto userDto = convertUserObjToUserDto(userObj);
                return userDto;
            }
        }
        return null;
    }


    public UserDto convertUserObjToUserDto(User userObj) {
        UserDto userDto = new UserDto(userObj.getName(), userObj.getEmail());
        userDto.setUserId(userObj.getUserId());
        return userDto;
    }




}
