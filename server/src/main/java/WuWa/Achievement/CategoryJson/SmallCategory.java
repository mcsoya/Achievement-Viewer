package WuWa.Achievement.CategoryJson;

import java.util.ArrayList;
import java.util.List;

// 소주제
public class SmallCategory {
    private String name;
    private List<ItemCategory> itemCategories = new ArrayList<>();

    public SmallCategory(String name) {
        this.name = name;
    }

    //----------------------------------------------------------------------------
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ItemCategory> getItemCategories() {
        return itemCategories;
    }

    public void setItemCategories(List<ItemCategory> itemCategories) {
        this.itemCategories = itemCategories;
    }

    public void addItemCategory(ItemCategory itemCategory) {
        this.itemCategories.add(itemCategory);
    }
}
