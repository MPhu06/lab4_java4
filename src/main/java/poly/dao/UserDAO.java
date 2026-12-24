package poly.dao;

import poly.entity.User;
import java.util.List;

public interface UserDAO {
    List<User> findAll();
    User findById(String id);
    User findByIdOrEmail(String idOrEmail);
    void create(User item);
    void update(User item);
    void deleteById(String id);
}
