package WuWa.Achievement.Service;

import WuWa.Achievement.Repository.Achievement;
import WuWa.Achievement.Repository.AchievementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AchievementService {
    private final AchievementRepository achievementRepository;

    public AchievementService(AchievementRepository achievementRepository) {
        this.achievementRepository = achievementRepository;
    }

    // 전체 업적 조회
    @Transactional
    public List<Achievement> findAchievements() {
        return achievementRepository.findAll();
    }
}
