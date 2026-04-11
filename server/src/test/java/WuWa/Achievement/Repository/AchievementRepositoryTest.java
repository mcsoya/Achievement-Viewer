package WuWa.Achievement.Repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AchievementRepositoryTest {
    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private DataSource dataSource;

    @Test
    public void checkDbUrl() throws SQLException {
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("DB URL: " + conn.getMetaData().getURL());
        }
    }

    @Test
    @Transactional
    public void findAll() {
        List<Achievement> all = achievementRepository.findAll();

        System.out.println("================= 실행 =======================");
        System.out.println("크기: " + all.size());
        all.forEach(System.out::println);
    }

    @Test
    public void save() {
        Achievement data = new Achievement();
        data.setID(1L);
        data.setTitle("안녕");
        data.setContent("나는!");
        data.setReward(1);
        data.setBig_category("A");
        data.setSmall_category("-2");
        data.setHidden(false);

        achievementRepository.save(data);
        findAll();
    }
}