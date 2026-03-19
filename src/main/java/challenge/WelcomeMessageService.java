package challenge;

public class WelcomeMessageService {
    public String createMessage(User user) {
        return "Welcome, " + user.getName() + "!";
    }
}
