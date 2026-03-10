package dao;

import dao.custom.*;
import dao.impl.*;

public class DAOFactory {

    private static DAOFactory instance;
    private DAOFactory() {}

    public static DAOFactory getInstance() {
        if (instance == null) instance = new DAOFactory();
        return instance;
    }

    public enum DAOTypes {
        CUSTOMER, USER, VEHICLE, SERVICE, ITEM, CATEGORY, INVOICE, PAYMENT
    }

    public SuperDAO getDAO(DAOTypes type) {
        switch (type) {
            case CUSTOMER: return new CustomerDAOImpl();
            case USER:     return new UserDAOImpl();
            case VEHICLE:  return new VehicleDAOImpl();
            case SERVICE:  return new ServiceDAOImpl();
            case ITEM:     return new ItemDAOImpl();
            case CATEGORY: return new CategoryDAOImpl();
            case INVOICE:  return new InvoiceDAOImpl();
            case PAYMENT:  return new PaymentDAOImpl();
            default:       return null;
        }
    }
}
