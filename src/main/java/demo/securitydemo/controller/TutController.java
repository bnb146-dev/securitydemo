package demo.securitydemo.controller;

import demo.securitydemo.model.Tutorial;
import demo.securitydemo.payload.request.AddTutorialRequest;
import demo.securitydemo.payload.response.TutorialResponse;
import demo.securitydemo.repository.TutorialRepository;
import demo.securitydemo.service.TutorialService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/")
public class TutController {
    private final TutorialService tutorialService;

    public TutController(TutorialService tutorialService) {
        this.tutorialService = tutorialService;
    }

    @GetMapping("/tutorials")
    public List<TutorialResponse> getAllTutorials() {
        return tutorialService.getAllTutorials();
    }

    @GetMapping("/tutorials/{title}")
    public Tutorial getTutorialByTitle(@PathVariable String title) {
        return tutorialService.getTutorial(title);
    }

    @PostMapping("/tutorials")
    public Tutorial createTutorial(@Valid @RequestBody AddTutorialRequest addTutorialRequest) {
        return tutorialService.saveTutorial(addTutorialRequest);
    }

    @DeleteMapping("/tutorials/{title}")
    public String deleteTutorial(@PathVariable String title) {
        return tutorialService.deleteTutorial(title);
    }

}
