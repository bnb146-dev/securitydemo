package demo.securitydemo.payload.response;

public class LogoutResponse {
    String message;

    public LogoutResponse(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
