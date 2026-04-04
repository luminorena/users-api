package rest.api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import rest.api.model.user.UserDto;

public interface UserService {

    Page<UserDto> getAllUsers(Pageable pageable);
    UserDto getUserById(long id);
    UserDto createUser(String login, String email);
    UserDto updateUser(long id, String login, String email);
    boolean deleteUser(long id);
}
