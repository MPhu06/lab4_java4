package poly.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Videos")
public class Video {
    @Id
    @Column(name = "Id", length = 20, nullable = false)
    private String id;
    @Column(name = "Title", length = 100, nullable = false)
    private String title;
    @Column(name = "Poster", length = 255)
    private String poster;
    @Column(name = "Views", nullable = false)
    private Integer views = 0;
    @Column(name = "Description", length = 2000)
    private String description;
    @Column(name = "Active", nullable = false)
    private Boolean active = true;
    @OneToMany(mappedBy = "video")
    private List<Favorite> favorites = new ArrayList<>();
    @OneToMany(mappedBy = "video")
    private List<Share> shares = new ArrayList<>();

    public Video() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    public Integer getViews() { return views; }
    public void setViews(Integer views) { this.views = views; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
    public List<Share> getShares() { return shares; }
    public void setShares(List<Share> shares) { this.shares = shares; }
}
