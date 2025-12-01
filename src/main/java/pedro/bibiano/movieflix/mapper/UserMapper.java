package pedro.bibiano.movieflix.mapper;

import lombok.experimental.UtilityClass;
import pedro.bibiano.movieflix.controller.request.UserRequest;
import pedro.bibiano.movieflix.controller.response.UserResponse;
import pedro.bibiano.movieflix.entity.User;

@UtilityClass
public class UserMapper {

    public static User toUser(UserRequest request){
        return User.builder()
                .name(request.name())
                .email(request.email())
                .password(request.password())
                .build();
    }
    public static UserResponse toUserResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();

    }
}
