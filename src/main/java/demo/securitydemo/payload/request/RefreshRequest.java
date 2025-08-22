package demo.securitydemo.payload.request;

public class RefreshRequest {
    String refreshToken;

    public RefreshRequest(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    public String getRefreshToken() {
        return refreshToken;
    }

}
