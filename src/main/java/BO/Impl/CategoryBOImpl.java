package BO.impl;

import BO.custom.CategoryBO;
import dao.DAOFactory;
import dao.custom.CategoryDAO;
import dto.CategoryDTO;
import entity.Category;
import java.util.ArrayList;
import java.util.List;

public class CategoryBOImpl implements CategoryBO {

    private final CategoryDAO categoryDAO =
            (CategoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CATEGORY);

    @Override
    public boolean saveCategory(CategoryDTO dto) throws Exception {
        return categoryDAO.save(new Category(dto.getCategoryName()));
    }

    @Override
    public boolean updateCategory(CategoryDTO dto) throws Exception {
        return categoryDAO.update(new Category(dto.getCategoryId(), dto.getCategoryName()));
    }

    @Override
    public boolean deleteCategory(String id) throws Exception {
        return categoryDAO.delete(id);
    }

    @Override
    public CategoryDTO searchCategory(String id) throws Exception {
        Category c = categoryDAO.search(id);
        return c == null ? null : new CategoryDTO(c.getCategoryId(), c.getCategoryName());
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws Exception {
        List<CategoryDTO> dtoList = new ArrayList<>();
        for (Category c : categoryDAO.getAll())
            dtoList.add(new CategoryDTO(c.getCategoryId(), c.getCategoryName()));
        return dtoList;
    }
}
