package poly.dao;

import poly.entity.Favorite;
import poly.utils.XJPA;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class FavoriteDAOImpl implements FavoriteDAO {
    private final EntityManager em = XJPA.getEntityManager();
    public List<Favorite> findAll() { return em.createQuery("SELECT o FROM Favorite o", Favorite.class).getResultList(); }
    public Favorite findById(Long id) { return em.find(Favorite.class, id); }
    public void create(Favorite item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.persist(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void update(Favorite item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.merge(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void deleteById(Long id) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); Favorite item = em.find(Favorite.class, id); if (item != null) em.remove(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
}
