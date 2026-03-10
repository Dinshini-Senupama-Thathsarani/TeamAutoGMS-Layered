package BO.custom;

import BO.SuperBO;
import dto.CustomerDTO;
import java.util.List;

public interface CustomerBO extends SuperBO {
    boolean saveCustomer(CustomerDTO dto) throws Exception;
    boolean updateCustomer(CustomerDTO dto) throws Exception;
    boolean deleteCustomer(String id) throws Exception;
    CustomerDTO searchCustomer(String id) throws Exception;
    List<CustomerDTO> getAllCustomers() throws Exception;
    void printCustomerReport() throws Exception;
}
