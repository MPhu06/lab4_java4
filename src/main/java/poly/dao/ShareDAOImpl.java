package poly.dao;

import poly.entity.Share;
import poly.utils.XJPA;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class ShareDAOImpl implements ShareDAO {
    private final EntityManager em = XJPA.getEntityManager();
    public List<Share> findAll() { return em.createQuery("SELECT o FROM Share o", Share.class).getResultList(); }
    public Share findById(Long id) { return em.find(Share.class, id); }
    public List<Share> findSharesIn2024() {
        return em.createQuery("SELECT s FROM Share s WHERE YEAR(s.shareDate) = 2024 ORDER BY s.shareDate", Share.class)
                .getResultList();
    }
    public List<Object[]> findShareReport() {
        return em.createQuery("SELECT s.video.title, COUNT(s), MIN(s.shareDate), MAX(s.shareDate) " +
                "FROM Share s GROUP BY s.video.id, s.video.title ORDER BY s.video.title", Object[].class).getResultList();
    }
    public void create(Share item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.persist(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void update(Share item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.merge(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void deleteById(Long id) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); Share item = em.find(Share.class, id); if (item != null) em.remove(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
}
