package rest.api.entities;

import lombok.*;

@Getter
@Setter
@ToString
public class UserEntity {
    private Long id;
    private String login;
    private String email;

    public UserEntity(String login, String email) {
        this.login = login;
        this.email = email;
    }

    public UserEntity(Long id, String login, String email) {
        this.id = id;
        this.login = login;
        this.email = email;
    }

    public UserEntity() {
    }
}
