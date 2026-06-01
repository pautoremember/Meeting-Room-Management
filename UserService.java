package project.portfolio.service;

import project.portfolio.model.User;
import project.portfolio.repository.UserRepository;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class UserService {
    private UserRepository userRepository;

    public List<User> getAllUsers() { return userRepository.findAll(); }
    public Optional<User> getUserById(String id) { return userRepository.findById(id); }
    public User createUser(User user) { return userRepository.save(user); }
    public void deleteUser(String id) { userRepository.deleteById(id); }
    public User updateUser(User user, String id) { return userRepository.save(user); }
}