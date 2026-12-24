package poly.dao;

import poly.entity.User;
import poly.utils.XJPA;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class UserDAOImpl implements UserDAO {
    private final EntityManager em = XJPA.getEntityManager();
    public List<User> findAll() { return em.createQuery("SELECT o FROM User o", User.class).getResultList(); }
    public User findById(String id) { return em.find(User.class, id); }
    public User findByIdOrEmail(String idOrEmail) {
        List<User> users = em.createQuery("SELECT o FROM User o WHERE o.id = :value OR o.email = :value", User.class)
                .setParameter("value", idOrEmail).setMaxResults(1).getResultList();
        return users.isEmpty() ? null : users.get(0);
    }
    public void create(User item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.persist(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void update(User item) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); em.merge(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
    public void deleteById(String id) { EntityTransaction tx = em.getTransaction(); try { tx.begin(); User item = em.find(User.class, id); if (item != null) em.remove(item); tx.commit(); } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; } }
}
