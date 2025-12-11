package dao;

import model.Bug;
import jakarta.persistence.*;
import java.util.List;

public class BugDAO {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("BugPU");

    public List<Bug> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Bug> bugs = em.createQuery("SELECT b FROM Bug b", Bug.class).getResultList();
        em.close();
        return bugs;
    }

    public Bug findById(int id) {
        EntityManager em = emf.createEntityManager();
        Bug bug = em.find(Bug.class, id);
        em.close();
        return bug;
    }

    public Bug save(Bug bug) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Bug managed = em.merge(bug);
        em.getTransaction().commit();
        em.close();
        return managed;
    }

    public Bug update(Bug bug) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Bug updated = em.merge(bug);
        em.getTransaction().commit();
        em.close();
        return updated;
    }

    public boolean delete(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Bug bug = em.find(Bug.class, id);
        boolean deleted = false;
        if (bug != null) {
            em.remove(bug);
            deleted = true;
        }
        em.getTransaction().commit();
        em.close();
        return deleted;
    }
}
