package WuWa.Achievement.Service;

import WuWa.Achievement.Repository.Category;
import WuWa.Achievement.Repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    public List<Category> findCategories() {
        return categoryRepository.findAll();
    }
}
