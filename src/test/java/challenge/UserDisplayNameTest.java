package challenge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserDisplayNameTest {

    @Test
    void profileCardUsesDisplayName() {
        User user = new User("internal_jdoe", "John Doe");
        user.setDisplayName("Johnny");

        ProfileCardRenderer renderer = new ProfileCardRenderer();

        assertEquals("Johnny", renderer.renderTitle(user));
    }

    @Test
    void welcomeMessageUsesDisplayName() {
        User user = new User("internal_jdoe", "John Doe");
        user.setDisplayName("Johnny");

        WelcomeMessageService service = new WelcomeMessageService();

        assertEquals("Welcome, Johnny!", service.createMessage(user));
    }

    @Test
    void auditLogStillUsesCanonicalName() {
        User user = new User("internal_jdoe", "John Doe");
        user.setDisplayName("Johnny");

        AuditService auditService = new AuditService();

        assertEquals("Created user John Doe", auditService.createdUser(user));
    }

    @Test
    void searchKeyStillUsesCanonicalName() {
        User user = new User("internal_jdoe", "John Doe");
        user.setDisplayName("Johnny");

        UserSearchKeyBuilder builder = new UserSearchKeyBuilder();

        assertEquals("internal_jdoe:john_doe", builder.build(user));
    }

    @Test
    void fallsBackToNameWhenDisplayNameNotSet() {
        User user = new User("internal_jdoe", "John Doe");

        ProfileCardRenderer renderer = new ProfileCardRenderer();
        WelcomeMessageService service = new WelcomeMessageService();

        assertEquals("John Doe", renderer.renderTitle(user));
        assertEquals("Welcome, John Doe!", service.createMessage(user));
    }
}
