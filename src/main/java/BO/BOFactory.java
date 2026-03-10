package BO;

import BO.custom.*;
import BO.impl.*;

public class BOFactory {

    private static BOFactory instance;
    private BOFactory() {}

    public static BOFactory getInstance() {
        if (instance == null) instance = new BOFactory();
        return instance;
    }

    public enum BOTypes {
        CUSTOMER, USER, VEHICLE, SERVICE, ITEM, CATEGORY, INVOICE, PAYMENT
    }

    public SuperBO getBO(BOTypes type) {
        switch (type) {
            case CUSTOMER: return new CustomerBOImpl();
            case USER:     return new UserBOImpl();
            case VEHICLE:  return new VehicleBOImpl();
            case SERVICE:  return new ServiceBOImpl();
            case ITEM:     return new ItemBOImpl();
            case CATEGORY: return new CategoryBOImpl();
            case INVOICE:  return new InvoiceBOImpl();
            case PAYMENT:  return new PaymentBOImpl();
            default:       return null;
        }
    }
}
