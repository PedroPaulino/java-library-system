package service;

import java.util.List;
import java.util.UUID;

import domain.User;

public interface UserService {

    public User registerUser(User name);

    public User getUserById(UUID id);

    public List<User> getAllUsers();
}
