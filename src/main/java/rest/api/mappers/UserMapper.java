package rest.api.mappers;

import org.mapstruct.Mapper;
import rest.api.entities.UserEntity;
import rest.api.model.user.UserDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity toEntity(UserDto dto);
    UserDto toDto(UserEntity entity);
    List<UserDto> toDtoList(List<UserEntity> entities);
}
