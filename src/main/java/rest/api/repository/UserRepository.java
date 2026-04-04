package rest.api.repository;

import rest.api.entities.UserEntity;

import java.util.List;

public interface UserRepository {

    List<UserEntity> findAll();
    UserEntity getUserById(long id);
    UserEntity insert(UserEntity user);
    UserEntity save(UserEntity user);
    void deleteById(long id);
}
