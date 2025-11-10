package service;

import model.User;
import repository.UserRepository;
import validator.UserValidator;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator;

    public UserService(UserRepository userRepository, UserValidator userValidator) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
    }

    public boolean register(User user) throws SQLException {
        userValidator.validateNewUser(user);
        String hash = userValidator.hashPassword(user.getPasswordHash());
        user.setPasswordHash(hash);
        return userRepository.createUser(user);
    }

    public Optional<User> login(String email, String plainPassword) throws SQLException {
    	userValidator.validateLoginFields(email, plainPassword);
        String hashed = userValidator.hashPassword(plainPassword);
        return userRepository.login(email, hashed);
    }

    public Optional<User> findByEmail(String email) throws SQLException {
        return userRepository.findByEmail(email);
    }
    
    public List<User> listAllUsers() throws SQLException {
    	return userRepository.findAll();
    	}
    
}
