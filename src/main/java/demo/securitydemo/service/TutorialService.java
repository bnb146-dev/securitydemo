package demo.securitydemo.service;

import demo.securitydemo.model.Tutorial;
import demo.securitydemo.payload.request.AddTutorialRequest;
import demo.securitydemo.payload.response.TutorialResponse;
import demo.securitydemo.repository.TutorialRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class TutorialService {
    private final TutorialRepository tutorialRepository;

    public TutorialService(TutorialRepository tutorialRepository) {
        this.tutorialRepository = tutorialRepository;
    }
    public List<TutorialResponse> getAllTutorials() {
        return tutorialRepository.findAll()
                .stream().map(tutorial -> new TutorialResponse(tutorial.getTitle(), tutorial.getDescription()))
                .collect(Collectors.toList());
    }

    public Tutorial getTutorial(String title) {
        return tutorialRepository.findTutorialByTitle(title)
                .orElseThrow(() -> new NoSuchElementException("Tutorial not found."));
    }

    @Transactional
    public Tutorial saveTutorial(AddTutorialRequest addTutorial) {
        Tutorial tutorial = new Tutorial(addTutorial.getTitle(), addTutorial.getDescription(), addTutorial.getText());
        tutorialRepository.save(tutorial);
        return tutorial;
    }

    @Transactional
    public String deleteTutorial(String title) {
        if (tutorialRepository.existsByTitle(title)) {
            tutorialRepository.deleteByTitle(title);
            return "Tutorial with title " + title + " has been deleted.";
        } else {
            throw new NoSuchElementException("Tutorial with id " + title + " not found.");
        }
    }

}
