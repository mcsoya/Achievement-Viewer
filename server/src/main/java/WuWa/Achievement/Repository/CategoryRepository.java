package WuWa.Achievement.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class CategoryRepository {
    @PersistenceContext
    private EntityManager em;

    public List<Category> findAll() {
        return em.createQuery("SELECT a FROM Category a ORDER BY a.id asc", Category.class).getResultList();
    }
}
