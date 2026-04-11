package WuWa.Achievement.CategoryJson;

import WuWa.Achievement.Repository.Achievement;

// 세부내용
public class ItemCategory {
    private Long id;
    private String title;
    private String description;
    private int reward;
    private boolean hidden;

    public ItemCategory(Achievement achievement) {
        this.id = achievement.getID();
        this.title = achievement.getTitle();
        this.description = achievement.getContent();
        this.reward = achievement.getReward();
        this.hidden = achievement.isHidden();
    }

    //--------------------------------------------------------------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getReward() {
        return reward;
    }

    public void setReward(int reward) {
        this.reward = reward;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }
}
