package soap;

import model.User;
import jakarta.jws.WebService;
import java.util.List;
import java.util.ArrayList;

@WebService
public class UserSOAPService {
    private static List<User> users = new ArrayList<>();

    public void createUser(User user) { users.add(user); }
    public User getUser(int id) { return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null); }
    public void updateUser(User user) {
        users.removeIf(u -> u.getId() == user.getId());
        users.add(user);
    }
    public void deleteUser(int id) { users.removeIf(u -> u.getId() == id); }
    public List<User> getAllUsers() { return users; }
}

