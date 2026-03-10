package dao.custom;

import dao.CrudDAO;
import entity.Service;

public interface ServiceDAO extends CrudDAO<Service, String> {
    boolean saveServiceWithTransaction(Service service, int usedQty) throws Exception;
}
