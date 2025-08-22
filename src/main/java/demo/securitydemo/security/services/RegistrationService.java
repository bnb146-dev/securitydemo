package demo.securitydemo.security.services;

import demo.securitydemo.model.EnumRole;
import demo.securitydemo.model.Role;
import demo.securitydemo.model.User;
import demo.securitydemo.payload.request.RegistrationRequest;
import demo.securitydemo.payload.response.RegistrationResponse;
import demo.securitydemo.repository.RoleRepository;
import demo.securitydemo.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.ValidationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class RegistrationService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegistrationResponse register(RegistrationRequest registrationRequest) {
        if (userRepository.findByUsername(registrationRequest.getUsername()).isPresent()) {
            throw new ValidationException("Username already exists");
        }
        Role userRole = new Role(EnumRole.ROLE_USER);
        roleRepository.save(userRole);
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);

        User user = new User();
        user.setUsername(registrationRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));
        user.setRoles(roles);
        userRepository.save(user);

        return new RegistrationResponse(user.getUsername(), "Registration Successful");
    }
}
