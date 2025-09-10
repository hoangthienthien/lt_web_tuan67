package repository;

import model.Category;
import model.User;

import java.util.List;

public interface ICategoryRepository {
    void add(Category category);
    void update(Category category);
    void delete(int id);
    Category findById(int id);
    List<Category> findAll();               // tất cả category
    List<Category> findByUser(User user);   // category của 1 user
}
