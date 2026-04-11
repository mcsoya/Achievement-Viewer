package WuWa.Achievement;

import WuWa.Achievement.Repository.AchievementRepository;
import WuWa.Achievement.Repository.CategoryRepository;
import WuWa.Achievement.Service.AchievementService;
import WuWa.Achievement.Service.CategoryService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
    private final AchievementRepository achievementRepository;
    private final CategoryRepository categoryRepository;

    @Autowired
    public SpringConfig(AchievementRepository achievementRepository, CategoryRepository categoryRepository) {
        this.achievementRepository = achievementRepository;
        this.categoryRepository = categoryRepository;
    }

    @Bean
    public AchievementService achievementService() {
        return new AchievementService(achievementRepository);
    }

    @Bean
    public CategoryService categoryService() {
        return new CategoryService(categoryRepository);
    }
}
