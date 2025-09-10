package service;

import model.Category;
import model.User;
import repository.CategoryRepositoryImpl;
import repository.ICategoryRepository;

import java.util.List;

public class CategoryServiceImpl implements ICategoryService {
    private final ICategoryRepository categoryRepo = new CategoryRepositoryImpl();

    @Override
    public void add(Category category) {
        categoryRepo.add(category);
    }

    @Override
    public void update(Category category) {
        categoryRepo.update(category);
    }

    @Override
    public void delete(int id) {
        categoryRepo.delete(id);
    }

    @Override
    public Category findById(int id) {
        return categoryRepo.findById(id);
    }

    @Override
    public List<Category> findAll() {
        return categoryRepo.findAll();
    }

    @Override
    public List<Category> findByUser(User user) {
        return categoryRepo.findByUser(user);
    }
}
