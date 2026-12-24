package poly.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Users", uniqueConstraints = @UniqueConstraint(columnNames = "Email"))
public class User {
    @Id
    @Column(name = "Id", length = 20, nullable = false)
    private String id;
    @Column(name = "Password", length = 50, nullable = false)
    private String password;
    @Column(name = "Email", length = 50, nullable = false, unique = true)
    private String email;
    @Column(name = "Fullname", length = 50, nullable = false)
    private String fullname;
    @Column(name = "Admin", nullable = false)
    private Boolean admin = false;
    @OneToMany(mappedBy = "user")
    private List<Favorite> favorites = new ArrayList<>();
    @OneToMany(mappedBy = "user")
    private List<Share> shares = new ArrayList<>();

    public User() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public Boolean getAdmin() { return admin; }
    public void setAdmin(Boolean admin) { this.admin = admin; }
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
    public List<Share> getShares() { return shares; }
    public void setShares(List<Share> shares) { this.shares = shares; }
}
