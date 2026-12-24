package poly.dao;

import poly.entity.Video;
import java.util.List;

public interface VideoDAO {
    List<Video> findAll();
    Video findById(String id);
    List<Video> searchByTitle(String keyword);
    List<Video> findTop10MostFavorited();
    List<Video> findNotFavorited();
    void create(Video item);
    void update(Video item);
    void deleteById(String id);
}
