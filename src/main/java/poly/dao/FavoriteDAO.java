package poly.dao;

import poly.entity.Favorite;
import java.util.List;

public interface FavoriteDAO {
    List<Favorite> findAll();
    Favorite findById(Long id);
    void create(Favorite item);
    void update(Favorite item);
    void deleteById(Long id);
}
