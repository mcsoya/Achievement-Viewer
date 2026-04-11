package WuWa.Achievement.Repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "WW_CATEGORY")
public class Category {
    @Id @Column(name = "BIG_CATEGORY", length = 50, nullable = false)
    private String big_category;

    @Id @Column(name = "SMALL_CATEGORY", length = 50, nullable = false)
    private String small_category;

    @Column(name = "TURN")
    private int turn;
    // --------------------------------------------------------------------------------------------
    public String getBig_category() {
        return big_category;
    }

    public void setBig_category(String big_category) {
        this.big_category = big_category;
    }

    public String getSmall_category() {
        return small_category;
    }

    public void setSmall_category(String small_category) {
        this.small_category = small_category;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }
}
