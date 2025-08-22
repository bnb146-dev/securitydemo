package demo.securitydemo.repository;

import demo.securitydemo.model.Tutorial;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TutorialRepository extends JpaRepository<Tutorial, Long> {
    Optional<Tutorial> findTutorialByTitle(@NotBlank String title);

    boolean existsByTitle(String title);

    void deleteByTitle(String title);
}
