package demo.securitydemo.model;

import jakarta.persistence.*;

@Entity
@Table(name="refreshTokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false )
    private String token;

    public RefreshToken() {}
    public RefreshToken(String token) {
        this.token = token;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

}
