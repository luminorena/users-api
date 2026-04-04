package rest.api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rest.api.entities.UserEntity;
import rest.api.exception.UserNotFoundException;
import rest.api.mappers.UserMapper;
import rest.api.model.user.UserDto;
import rest.api.repository.UserRepository;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;

    @Override
    public Page<UserDto> getAllUsers(Pageable pageable) {

      List<UserEntity> entities = userRepository.findAll();
      List<UserDto> userDtos = mapper.toDtoList(entities);

        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), userDtos.size());

        List<UserDto> pageList = (start <= end) ? userDtos.subList(start, end) : Collections.emptyList();
        log.info(pageList.toString());

        return new PageImpl<>(pageList, pageable, userDtos.size());
    }

    @Override
    public UserDto getUserById(long id) {
        UserEntity entity;
        entity = userRepository.getUserById(id);
        if (entity == null) {
            log.error("Пользователь с id {} не существует", id);
            throw new UserNotFoundException("Пользователь с id " + id +" не существует");
        }
        else log.info(mapper.toDto(entity).toString());
        return mapper.toDto(entity);
    }

    @Override
    public UserDto createUser( String login, String email) {
        UserEntity entity = new UserEntity(login, email);
        UserEntity user = userRepository.save(entity);
        log.info("Пользователь " + user + " сохранён успешно");
        return mapper.toDto(entity);
    }

    @Override
    public UserDto updateUser(long id, String login, String email) {
        UserEntity entity = userRepository.getUserById(id);
        if (entity == null) {
            log.error("Пользователь с id " + id + " не найден");
            throw new UserNotFoundException("Пользователь с id " + id + " не найден");
        }
        entity.setLogin(login);
        entity.setEmail(email);
        userRepository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public boolean deleteUser(long id) {
        UserEntity entity;
        entity = userRepository.getUserById(id);
        if (entity != null) {
            userRepository.deleteById(id);
            return true;
        }
        else {
            log.error("Пользователь с id " + id + " не существует");
            throw new UserNotFoundException("Пользователь с id " + id + " не существует");
        }
    }
}
