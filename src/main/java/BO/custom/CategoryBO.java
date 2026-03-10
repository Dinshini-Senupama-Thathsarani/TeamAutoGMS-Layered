package BO.custom;

import BO.SuperBO;
import dto.CategoryDTO;
import java.util.List;

public interface CategoryBO extends SuperBO {
    boolean saveCategory(CategoryDTO dto) throws Exception;
    boolean updateCategory(CategoryDTO dto) throws Exception;
    boolean deleteCategory(String id) throws Exception;
    CategoryDTO searchCategory(String id) throws Exception;
    List<CategoryDTO> getAllCategories() throws Exception;
}
