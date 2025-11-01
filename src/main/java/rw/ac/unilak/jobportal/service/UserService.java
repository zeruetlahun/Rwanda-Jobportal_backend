package rw.ac.unilak.jobportal.service;

import rw.ac.unilak.jobportal.entity.User;
import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id);
    List<User> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    boolean existsByEmail(String email);
    User getUserByEmail(String email);
}
