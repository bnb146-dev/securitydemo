package demo.securitydemo.payload.response;

import java.util.List;

public class AuthResponse {
    private String authToken;
    private String refreshToken;
    private String username;
    private Long expiresAt;

    private List<String> roles;

    public AuthResponse(String authToken,  String refreshToken, Long expiresAt) {
        this.authToken = authToken;
        this.refreshToken = refreshToken;
        this.expiresAt = expiresAt;
    }

    public AuthResponse(String authToken, String refreshToken, String username, Long expiresAt, List<String> roles) {
        this.authToken = authToken;
        this.refreshToken = refreshToken;
        this.username = username;
        this.expiresAt = expiresAt;
        this.roles = roles;
    }
    public String getAuthToken() {
        return authToken;
    }
    public void setAuthToken(String token) {
        this.authToken = token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }
    public void setRefreshToken(String token) {
        this.refreshToken = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public Long getExpiresAt() {
        return expiresAt;
    }
    public void setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
    }
    public List<String> getRoles() {
        return roles;
    }
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
