package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import domain.User;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    public User registerUser(User user){

        users.add(user);
        return user;

    }

    public User getUserById(UUID id){
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<User> getAllUsers(){
        return users;
    }

}
