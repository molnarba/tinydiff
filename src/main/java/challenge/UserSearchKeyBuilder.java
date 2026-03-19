package challenge;

public class UserSearchKeyBuilder {
    public String build(User user) {
        return user.getUsername() + ":" + user.getName().toLowerCase().replace(" ", "_");
    }
}
