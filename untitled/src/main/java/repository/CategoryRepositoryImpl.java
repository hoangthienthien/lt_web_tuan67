package repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Category;
import model.User;

import java.util.List;

public class CategoryRepositoryImpl implements ICategoryRepository {
    private final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("videohubPU");

    @Override
    public void add(Category category) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(category);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Category category) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(category);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Category c = em.find(Category.class, id);
        if (c != null) {
            em.remove(c);
        }
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Category findById(int id) {
        EntityManager em = emf.createEntityManager();
        Category c = em.find(Category.class, id);
        em.close();
        return c;
    }

    @Override
    public List<Category> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Category> list = em.createQuery("SELECT c FROM Category c", Category.class)
                .getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Category> findByUser(User user) {
        EntityManager em = emf.createEntityManager();
        List<Category> list = em.createQuery(
                        "SELECT c FROM Category c WHERE c.user = :user", Category.class)
                .setParameter("user", user)
                .getResultList();
        em.close();
        return list;
    }
}
