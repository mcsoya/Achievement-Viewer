package WuWa.Achievement.Controller;

import WuWa.Achievement.CategoryJson.BigCategory;
import WuWa.Achievement.CategoryJson.ItemCategory;
import WuWa.Achievement.CategoryJson.SmallCategory;
import WuWa.Achievement.Repository.Achievement;
import WuWa.Achievement.Repository.Category;
import WuWa.Achievement.Service.AchievementService;
import WuWa.Achievement.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class AchievementController {
    private final AchievementService achievementService;
    private final CategoryService categoryService;

    @Autowired
    public AchievementController(AchievementService achievementService, CategoryService categoryService) {
        this.achievementService = achievementService;
        this.categoryService = categoryService;
    }


    @GetMapping("/achievements")
    public List<BigCategory> achievementList() {
        List<Achievement> achievements = achievementService.findAchievements();
        List<Category> categories = categoryService.findCategories();
        Map<String, Integer> exists = new HashMap<>();

        categories.forEach(category -> {
            String key2 = String.format("%s__%s", category.getBig_category(), category.getSmall_category());
            int value = Integer.toString(category.getTurn()).charAt(0) - '0';

            if (!exists.containsKey(category.getBig_category())) exists.put(category.getBig_category(), value);
            if (!exists.containsKey(key2)) exists.put(key2, category.getTurn());
        });

        // 대주제, 소주제로 분류
        Map<String, Map<String, List<Achievement>>> grouped = achievements.stream().collect(Collectors.groupingBy(Achievement::getBig_category, Collectors.groupingBy(Achievement::getSmall_category)));
        List<BigCategory> result = new ArrayList<>();

        for(String big : grouped.keySet()){
            BigCategory bigCategory = new BigCategory(big);
            Map<String,List<Achievement>> smallMap = grouped.get(big);

            for(String small : smallMap.keySet()){
                SmallCategory smallCategory = new SmallCategory(small);

                for(Achievement a : smallMap.get(small)) smallCategory.addItemCategory(new ItemCategory(a));
                bigCategory.addSmallCategory(smallCategory);
            }

            result.add(bigCategory);
        }

        result.sort(Comparator.comparingInt(big -> exists.getOrDefault(big.getName(), Integer.MAX_VALUE)));

        // (2) 소주제 정렬
        for (BigCategory big : result) {
            big.getSmallCategories().sort(Comparator.comparingInt(small -> {
                String key = String.format("%s__%s", big.getName(), small.getName());
                return exists.getOrDefault(key, Integer.MAX_VALUE);
            }));
        }

        return result;
    }
}
