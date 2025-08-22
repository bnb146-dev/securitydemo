package demo.securitydemo.service;

import demo.securitydemo.model.EnumRole;
import demo.securitydemo.model.Role;
import demo.securitydemo.model.Tutorial;
import demo.securitydemo.model.User;
import demo.securitydemo.repository.RoleRepository;
import demo.securitydemo.repository.TutorialRepository;
import demo.securitydemo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository, RoleRepository roleRepository,PasswordEncoder passwordEncoder, TutorialRepository tutorialRepository) {
        return args -> {

            Role userRole = new Role(EnumRole.ROLE_USER);
            roleRepository.save(userRole);
            Role adminRole = new Role(EnumRole.ROLE_MODERATOR);
            roleRepository.save(adminRole);

            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole);
            User testUser = new User("testUser", passwordEncoder.encode("secureUserPass123"), userRoles);
            userRepository.save(testUser);
            System.out.println("Created default user: testUser");

            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(userRole);
            adminRoles.add(adminRole);
            User testAdmin = new User("testMod", passwordEncoder.encode("moderatorPass123"), adminRoles);
            userRepository.save(testAdmin);
            System.out.println("Created default moderator: testUser");

            Tutorial testTutorial1 = new Tutorial("testTutorial1",
                    "Mit dem englischen Lehnwort Tutorial bezeichnet man im neueren Sprachgebrauch eine schriftliche oder filmische Gebrauchsanleitung.",
                    "Tutorials, welche sich beispielsweise auf ein Programm, Gerät o. ä. beziehen, werden häufig vom Hersteller selbst, " +
                            "in anderen Bereichen auch von erfahrenen Benutzern erstellt und ermöglichen es Neulingen, " +
                            "ähnlich wie bei einer individuellen Schulung, Erfahrung zu sammeln und ohne Lehrkraft schnell Ergebnisse zu erzielen. " +
                            "Häufig beziehen sich Tutorials auf einen gewissen Bereich eines umfassenderen Themas und " +
                            "dienen somit der Einführung in ein Thema oder der Erklärung gewisser Themenabschnitte.");
            tutorialRepository.save(testTutorial1);
            Tutorial testTutorial2 = new Tutorial("testTutorial2",
                            "nur als Beispiel dienendes Bild ohne weitere Bedeutung" +
                                    "Beispielbild als Bildbeispiel" +
                                    "Ein Beispiel wird als Erläuterung oder Beweis für etwas Allgemeines oder als musterhafter Einzelfall oder Vorbild herangezogen.",
                    "Der zweite Wortbestandteil -spiel ist wie in Kirchspiel im Spätmittelhochdeutschen volksetymologisch an Spiel angelehnt worden. " +
                            "Das Grundwort dazu lautete im Althochdeutschen spel für Erzählung, Rede. " +
                            "Das mit bei- zusammengesetzte westgermanische Kompositum bīspil lehrhafter Spruch, Gleichnis " +
                            "bezeichnete zur Belehrung erdichtete Geschichte, Fabel, Gleichnis, Sprichwort und bedeutete das nebenbei Erzählte.");
            tutorialRepository.save(testTutorial2);
        };
    }
}
