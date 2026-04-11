package WuWa.Achievement.CategoryJson;

import java.util.ArrayList;
import java.util.List;

// 대주제
public class BigCategory {
    private String name;
    private List<SmallCategory> smallCategories = new ArrayList<>();

    public BigCategory(String name) {
        this.name = name;
    }

    //-----------------------------------------------------------------------------

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<SmallCategory> getSmallCategories() {
        return smallCategories;
    }

    public void setSmallCategories(List<SmallCategory> smallCategories) {
        this.smallCategories = smallCategories;
    }

    public void addSmallCategory(SmallCategory smallCategory) {
        this.smallCategories.add(smallCategory);
    }
}
