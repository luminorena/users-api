package rest.api.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import rest.api.configs.database.DbConnectionProvider;
import rest.api.entities.UserEntity;
import rest.api.exception.UpdateEntityException;
import rest.api.exception.UserNotFoundException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final DbConnectionProvider connectionProvider;

    @Override
    public UserEntity getUserById(long id) {
        String sql = "SELECT id, login, email FROM warehouse.users WHERE id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new UserEntity(
                            rs.getLong("id"),
                            rs.getString("login"),
                            rs.getString("email")
                    );
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            log.error("Пользователь не найден.");
            throw new UserNotFoundException("Пользователь не найден.", e);
        }
    }

    @Override
    public List<UserEntity> findAll() {
        List<UserEntity> users = new ArrayList<>();
        String sql = "SELECT id, login, email FROM warehouse.users";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                users.add(new UserEntity(
                        rs.getLong("id"),
                        rs.getString("login"),
                        rs.getString("email")));
            }
        } catch (SQLException e) {
            log.error("Ошибка вывода списка всех пользователей.");
            throw new UserNotFoundException("Ошибка вывода списка всех пользователей.", e);
        }
        return users;
    }

    @Override
    public UserEntity insert(UserEntity user) {
        String sql = "INSERT INTO warehouse.users (login, email) VALUES (?, ?)";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getEmail());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        user.setId(rs.getLong(1));
                    }
                }
            }

        } catch (SQLException e) {
            log.error("Ошибка добавления нового пользователя.");
            throw new UpdateEntityException("Ошибка добавления нового пользователя.", e);
        }
        return user;
    }


    @Override
    public UserEntity save(UserEntity user) {
        if (user.getId() == null) {
            return insert(user);
        } else {
            return update(user);
        }
    }

    private UserEntity update(UserEntity user){
        String sql = "UPDATE warehouse.users SET login=?, email=? WHERE id=?";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getEmail());
            stmt.setLong(3, user.getId());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                log.error("Ошибка записи данных пользователя.");
                throw new UpdateEntityException("Ошибка записи данных пользователя.");
            }
        } catch (SQLException e) {
            log.error("Ошибка записи данных пользователя.");
            throw new UpdateEntityException("Ошибка записи данных пользователя.", e);
        }
        return user;
    }


    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM warehouse.users WHERE id = ?";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            log.error("Ошибка удаления пользователя.");
            throw new UpdateEntityException("Ошибка удаления пользователя.", e);
        }
    }
}
