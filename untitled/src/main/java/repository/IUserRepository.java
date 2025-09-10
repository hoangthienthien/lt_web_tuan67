package repository;

import model.User;

public interface IUserRepository {
    User findByUsernameAndPassword(String username, String password);
    User findByEmail(String email);
    void updatePassword(Long id, String newPassword);
}
