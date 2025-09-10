package service;

import model.User;

public interface IUserService {
    User login(String username, String password);
    boolean resetPassword(String email);
}
