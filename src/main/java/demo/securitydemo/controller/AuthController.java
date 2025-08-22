package demo.securitydemo.controller;

import demo.securitydemo.payload.request.LoginRequest;
import demo.securitydemo.payload.request.RefreshRequest;
import demo.securitydemo.payload.request.RegistrationRequest;
import demo.securitydemo.payload.response.AuthResponse;
import demo.securitydemo.payload.response.LogoutResponse;
import demo.securitydemo.payload.response.RegistrationResponse;
import demo.securitydemo.security.services.AuthService;
import demo.securitydemo.security.services.RefreshTokenService;
import demo.securitydemo.security.services.LogoutService;
import demo.securitydemo.security.services.RegistrationService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final RegistrationService  registrationService;
    private final RefreshTokenService refreshService;
    private final LogoutService  logoutService;

    public AuthController(AuthService authService,
                          RegistrationService registrationService,
                          RefreshTokenService refreshService,
                          LogoutService logoutService) {
        this.authService = authService;
        this.registrationService = registrationService;
        this.refreshService = refreshService;
        this.logoutService = logoutService;
    }


    @PostMapping("/login")
    public AuthResponse login(@Validated @RequestBody LoginRequest loginRequest) {
        return  authService.authenticate(loginRequest);
    }

    @PostMapping("/register")
    public RegistrationResponse registerUser(@Validated @RequestBody RegistrationRequest registrationRequest) {
        return registrationService.register(registrationRequest);
    }

    @PostMapping("/refresh")
    public AuthResponse refreshToken(@RequestBody RefreshRequest refreshRequest) {
      return refreshService.refreshAuthentication(refreshRequest);
    }
    @PostMapping("/logout")
    public LogoutResponse logout(@RequestBody RefreshRequest refreshRequest) {
        return logoutService.logout(refreshRequest);
    }
}
