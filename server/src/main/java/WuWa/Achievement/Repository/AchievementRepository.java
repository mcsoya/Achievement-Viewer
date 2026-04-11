package WuWa.Achievement.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class AchievementRepository {
    @PersistenceContext
    private EntityManager em;

    public void save(Achievement achievement) {
        em.persist(achievement);
    }

    public List<Achievement> findAll() {
        return em.createQuery("SELECT a FROM Achievement a ORDER BY a.id asc", Achievement.class).getResultList();
    }

}
