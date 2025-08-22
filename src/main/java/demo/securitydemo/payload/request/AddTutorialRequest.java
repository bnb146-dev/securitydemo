package demo.securitydemo.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddTutorialRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must not be longer than 100 characters")
    private String title;


    @NotBlank(message = "Description is required")
    @Size(min = 20, max = 500, message = "Description must be between 20 and 500 characters")
    private String description;
    @NotBlank(message = "Text is required")
    @Size(min = 200, message = "Text must be at least 200 characters")
    private String text;
    public AddTutorialRequest(String title, String description, String text) {
        this.title = title;
        this.description = description;
        this.text = text;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
