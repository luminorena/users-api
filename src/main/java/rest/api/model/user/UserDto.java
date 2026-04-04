package rest.api.model.user;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class UserDto {

    private long id;
    private String login;
    private String email;

    public UserDto(long id, String login, String email) {
        this.id = id;
        this.login = login;
        this.email = email;
    }

    public UserDto() {
    }
}
