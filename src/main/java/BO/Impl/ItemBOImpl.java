package BO.impl;

import BO.custom.ItemBO;
import dao.DAOFactory;
import dao.custom.ItemDAO;
import dto.ItemDTO;
import entity.Item;
import java.util.ArrayList;
import java.util.List;

public class ItemBOImpl implements ItemBO {

    private final ItemDAO itemDAO =
            (ItemDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.ITEM);

    private Item toEntity(ItemDTO dto) {
        return new Item(dto.getItemId(), dto.getItemName(), dto.getItemModel(), dto.getItemColor(),
                dto.getItemYear(), dto.getItemQuantity(), dto.getItemPrice(), dto.getCategoryId());
    }

    private ItemDTO toDTO(Item item) {
        return new ItemDTO(item.getItemId(), item.getItemName(), item.getItemModel(), item.getItemColor(),
                item.getItemYear(), item.getItemQuantity(), item.getItemPrice(), item.getCategoryId());
    }

    @Override
    public boolean saveItem(ItemDTO dto) throws Exception {
        return itemDAO.save(toEntity(dto));
    }

    @Override
    public boolean updateItem(ItemDTO dto) throws Exception {
        return itemDAO.update(toEntity(dto));
    }

    @Override
    public boolean deleteItem(String id) throws Exception {
        return itemDAO.delete(id);
    }

    @Override
    public ItemDTO searchItem(String id) throws Exception {
        Item item = itemDAO.search(id);
        return item == null ? null : toDTO(item);
    }

    @Override
    public List<ItemDTO> getAllItems() throws Exception {
        List<ItemDTO> dtoList = new ArrayList<>();
        for (Item item : itemDAO.getAll()) dtoList.add(toDTO(item));
        return dtoList;
    }

    @Override
    public List<Integer> getAllCategoryIds() throws Exception {
        return itemDAO.getAllCategoryIds();
    }
}
