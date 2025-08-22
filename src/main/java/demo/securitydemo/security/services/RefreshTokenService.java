package demo.securitydemo.security.services;

import demo.securitydemo.model.RefreshToken;
import demo.securitydemo.model.User;
import demo.securitydemo.payload.request.RefreshRequest;
import demo.securitydemo.payload.response.AuthResponse;
import demo.securitydemo.repository.RefreshTokenRepository;
import demo.securitydemo.repository.UserRepository;
import demo.securitydemo.security.CustomUserDetails;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;


@Service
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final JwtDecoder jwtDecoder;
    private final JwtEncoder jwtEncoder;
    private final JwtService jwtService;


    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository, UserRepository userRepository,
                               JwtDecoder jwtDecoder, JwtEncoder jwtEncoder, JwtService jwtService) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
        this.jwtDecoder = jwtDecoder;
        this.jwtEncoder = jwtEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse  refreshAuthentication (RefreshRequest authRequest) {
        String refreshToken = authRequest.getRefreshToken();
        if(validateToken(refreshToken)) {
            delete(refreshToken);
            Jwt jwt = jwtDecoder.decode(refreshToken);
            String username = jwt.getSubject();
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new AuthenticationServiceException("Invalid username"));
            CustomUserDetails customUserDetails = new CustomUserDetails(user);

            String newRefreshToken = generateRefreshToken(username);
            String newAccessToken = jwtService.generateJwtToken(customUserDetails);
            Long expiresAt = jwtService.extractExpiration(newAccessToken);
            return new  AuthResponse(newAccessToken, newRefreshToken, expiresAt);
        } else {
            throw new AuthenticationServiceException("Refresh token is invalid");
        }
    }

    public String generateRefreshToken(String username) {

        Instant now = Instant.now();
        JwtClaimsSet jwtClaims = JwtClaimsSet.builder()
                .issuer("refresh-service")
                .issuedAt(now)
                .expiresAt(now.plus(12, ChronoUnit.HOURS))
                .subject(username)
                .build();
        var encoderParams = JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), jwtClaims);
        String newRefreshToken = jwtEncoder.encode(encoderParams).getTokenValue();
        refreshTokenRepository.save(new RefreshToken(newRefreshToken));
        return newRefreshToken;
    }

    public boolean validateToken(String token) {
        if(refreshTokenRepository.findByToken(token).isPresent()) {
            Jwt jwt = jwtDecoder.decode(token);
            assert jwt.getExpiresAt() != null;
            return !jwt.getExpiresAt().isBefore(Instant.now());
        }else {
            return false;
        }
    }

    @Transactional
    public void delete(String token) {
       if(refreshTokenRepository.findByToken(token).isPresent()) {
           refreshTokenRepository.deleteByToken(token);
       }
    }

}
