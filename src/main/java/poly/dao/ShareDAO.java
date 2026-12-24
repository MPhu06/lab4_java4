package poly.dao;

import poly.entity.Share;
import java.util.List;

public interface ShareDAO {
    List<Share> findAll();
    Share findById(Long id);
    List<Share> findSharesIn2024();
    List<Object[]> findShareReport();
    void create(Share item);
    void update(Share item);
    void deleteById(Long id);
}
