package WuWa.Achievement.Repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void findAll() {
        List<Category> all = categoryRepository.findAll();

        System.out.println("================= 실행 =======================");
        System.out.println("크기: " + all.size());
        all.forEach(System.out::println);
    }
}