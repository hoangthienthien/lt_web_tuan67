package service;

import model.Category;
import model.User;

import java.util.List;

public interface ICategoryService {
    void add(Category category);
    void update(Category category);
    void delete(int id);
    Category findById(int id);
    List<Category> findAll();
    List<Category> findByUser(User user);
}
