package dao.custom;

import dao.CrudDAO;
import entity.Vehicle;

public interface VehicleDAO extends CrudDAO<Vehicle, String> {
    // All CRUD methods inherited from CrudDAO
    // Add Vehicle-specific methods here if needed
}
