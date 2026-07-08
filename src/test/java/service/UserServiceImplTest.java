package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import domain.User;
import repository.UserRepository;

public class UserServiceImplTest {
    private UserRepository repository;
    private UserServiceImpl service;

    @BeforeEach
    void setup(){
        repository = new UserRepository();
        service = new UserServiceImpl(repository);
    }

    @Test
    void shouldRegisterUserSuccesfully(){
        // Arrange
        User newUser = new User("Test User");

        // Act
        User response = service.registerUser(newUser);

        // Assert
        assertNotNull(response);
        assertEquals(newUser.getName(), response.getName());

    }

    @Test
    void shouldThrowExceptionWhenUserIsAlreadyRegistered(){
        // Arrange
        User newUser = new User("Test User");
        User alreadyRegisteredUser = service.registerUser(newUser);
        User sameIdUser = new User("Test User");
        sameIdUser.setId(alreadyRegisteredUser.getId());

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.registerUser(sameIdUser));

        // Assert
        assertEquals("User already registered.", exception.getMessage());

    }

    @Test
    void shouldReturnUserById(){
        // Arrange
        User newUser = new User("Test User");
        User alreadyRegisteredUser = service.registerUser(newUser);
        UUID knownUUID = alreadyRegisteredUser.getId();

        // Act
        User response = service.getUserById(knownUUID);

        // Assert
        assertNotNull(response);
        assertEquals(alreadyRegisteredUser.getId(), response.getId());
        assertEquals(alreadyRegisteredUser.getName(), response.getName());

    }

    @Test
    void shouldThrowExceptionWhenTheUserDoesNotExist(){
        // Arrange
        UUID nonexistentUser = UUID.randomUUID();
        
        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.getUserById(nonexistentUser));

        // Assert
        assertEquals("User does not exist.", exception.getMessage());
    }

    @Test
    void shouldReturnListOfUsers(){
        // Arrange
        User userOne = new User("Test User 1");
        User userTwo = new User("Test User 2");
        User userThree = new User("Test User 3");

        service.registerUser(userOne);
        service.registerUser(userTwo);
        service.registerUser(userThree);

        // Act
        List<User> users = service.getAllUsers();

        // Assert
        assertInstanceOf(ArrayList.class, users);
        assertTrue(users.contains(userOne));
        assertTrue(users.contains(userTwo));
        assertTrue(users.contains(userThree));
        assertEquals(3, users.size());
    }

    @Test
    void shouldThrowExceptionWhenThereAreNoUsersInRepository(){

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.getAllUsers());

        // Assert
        assertEquals("List of Users is empty.", exception.getMessage());

    }

}
