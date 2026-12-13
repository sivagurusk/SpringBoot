package Carpackage.Carproject.Model;

import jakarta.persistence.*;

@Entity
@Table(name ="staff")
public class StaffModel {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;

    public StaffModel() {

    }

    StaffModel(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getPassword() {
        return password;
    }
}
