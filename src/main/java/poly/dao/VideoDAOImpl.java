package poly.dao;

import poly.entity.Video;
import poly.utils.XJPA;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class VideoDAOImpl implements VideoDAO {
    private final EntityManager em = XJPA.getEntityManager();
    public List<Video> findAll() { return em.createQuery("SELECT o FROM Video o", Video.class).getResultList(); }
    public Video findById(String id) { return em.find(Video.class, id); }
    public List<Video> searchByTitle(String keyword) {
        return em.createQuery("SELECT o FROM Video o WHERE o.title LIKE :keyword", Video.class)
                .setParameter("keyword", "%" + keyword + "%").getResultList();
    }
    public List<Video> findTop10MostFavorited() {
        return em.createQuery("SELECT v FROM Video v LEFT JOIN v.favorites f GROUP BY v ORDER BY COUNT(f) DESC", Video.class)
                .setMaxResults(10).getResultList();
    }
    public List<Video> findNotFavorited() {
        return em.createQuery("SELECT v FROM Video v WHERE v.favorites IS EMPTY", Video.class).getResultList();
    }
    public void create(Video item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.persist(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void update(Video item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.merge(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void deleteById(String id) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); Video item = em.find(Video.class, id); if (item != null) em.remove(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
}
