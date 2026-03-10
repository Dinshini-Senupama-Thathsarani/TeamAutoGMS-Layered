package BO.custom;

import BO.SuperBO;
import dto.ItemDTO;
import java.util.List;

public interface ItemBO extends SuperBO {
    boolean saveItem(ItemDTO dto) throws Exception;
    boolean updateItem(ItemDTO dto) throws Exception;
    boolean deleteItem(String id) throws Exception;
    ItemDTO searchItem(String id) throws Exception;
    List<ItemDTO> getAllItems() throws Exception;
    List<Integer> getAllCategoryIds() throws Exception;
}
