package rest.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rest.api.model.user.UserDto;
import rest.api.service.UserService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users/v1")
public class UserController {
    private final UserService userService;

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable int id) {
       return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }

    @GetMapping("/users")
    public ResponseEntity<Page<UserDto>> getAllUsers(@RequestParam(defaultValue = "0") Integer page,
                                                     @RequestParam(defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        return new ResponseEntity<>(userService.getAllUsers(pageable), HttpStatus.OK);
    }

    @PostMapping("/add_user")
    public ResponseEntity<String> createUser(
            @RequestBody @Valid UserDto userDto) {
        userService.createUser(userDto.getLogin(), userDto.getEmail());
        return ResponseEntity
                .status(201)
                .body("Пользователь создан успешно");
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/user")
    public ResponseEntity<UserDto> updateProduct(
            @RequestBody @Valid UserDto userDto)  {
        UserDto response = userService.updateUser(
                userDto.getId(), userDto.getLogin(), userDto.getEmail()
        );
        return ResponseEntity
                .ok()
                .body(response);
    }
}