package dao.custom;

import dao.CrudDAO;
import entity.Customer;

// Extends CrudDAO with the Customer entity type
public interface CustomerDAO extends CrudDAO<Customer, String> {
    // All CRUD methods (save, update, delete, search, getAll)
    // are inherited from CrudDAO
    // Add any Customer-specific methods here if needed in the future
}
