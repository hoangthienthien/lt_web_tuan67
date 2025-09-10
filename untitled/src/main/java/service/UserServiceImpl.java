package service;

import model.User;
import repository.IUserRepository;
import repository.UserRepositoryImpl;

public class UserServiceImpl implements IUserService{
    private final IUserRepository userRepo = new UserRepositoryImpl();

    @Override
    public User login(String username, String password) {
        return userRepo.findByUsernameAndPassword(username, password);
    }

    @Override
    public boolean resetPassword(String email) {
        User user = userRepo.findByEmail(email);
        if (user != null) {
            userRepo.updatePassword(user.getId(), "123456"); // reset về mật khẩu mặc định
            return true;
        }
        return false;
    }
}
