package service;

import java.util.List;
import java.util.UUID;

import domain.User;
import repository.UserRepository;

public class UserServiceImpl implements UserService{
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(User user) {
        
        if (userRepository.getUserById(user.getId()) == null){
            return userRepository.registerUser(user);
        }else{
            throw new IllegalStateException("User already registered.");
        }
   
    }

    @Override
    public User getUserById(UUID id) {
        User userSearched = userRepository.getUserById(id);
        if( userSearched == null){
            throw new IllegalStateException("User does not exist.");
        }

        return userSearched;
    }

    @Override
    public List<User> getAllUsers() {
    
        List<User> users = userRepository.getAllUsers(); 

        if(users.isEmpty()){
            throw new IllegalStateException("List of Users is empty.");
        }

        return users;

    }
}
