package demo.securitydemo.security.services;

import demo.securitydemo.payload.request.RefreshRequest;
import demo.securitydemo.payload.response.LogoutResponse;
import jakarta.transaction.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class LogoutService {
    private final RefreshTokenService refreshTokenService;

    public LogoutService(RefreshTokenService refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    @Transactional
    public LogoutResponse logout(RefreshRequest refreshRequest) {
        SecurityContextHolder.clearContext();
        refreshTokenService.delete(refreshRequest.getRefreshToken());
        return new LogoutResponse("Successfully logged out");
    }
}
