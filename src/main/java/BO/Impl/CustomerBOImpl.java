package BO.impl;

import BO.custom.CustomerBO;
import dao.DAOFactory;
import dao.custom.CustomerDAO;
import dto.CustomerDTO;
import entity.Customer;
import java.io.InputStream;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.teamautogms.db.DBConnection;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class CustomerBOImpl implements CustomerBO {

    private final CustomerDAO customerDAO =
            (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    @Override
    public boolean saveCustomer(CustomerDTO dto) throws Exception {
        return customerDAO.save(new Customer(
                dto.getName(), dto.getMobile(), dto.getEmail(), dto.getAddress()));
    }

    @Override
    public boolean updateCustomer(CustomerDTO dto) throws Exception {
        return customerDAO.update(new Customer(
                dto.getId(), dto.getName(), dto.getMobile(), dto.getEmail(), dto.getAddress()));
    }

    @Override
    public boolean deleteCustomer(String id) throws Exception {
        return customerDAO.delete(id);
    }

    @Override
    public CustomerDTO searchCustomer(String id) throws Exception {
        Customer c = customerDAO.search(id);
        if (c == null) return null;
        return new CustomerDTO(c.getId(), c.getName(), c.getMobile(), c.getEmail(), c.getAddress());
    }

    @Override
    public List<CustomerDTO> getAllCustomers() throws Exception {
        List<CustomerDTO> dtoList = new ArrayList<>();
        for (Customer c : customerDAO.getAll())
            dtoList.add(new CustomerDTO(c.getId(), c.getName(), c.getMobile(), c.getEmail(), c.getAddress()));
        return dtoList;
    }

    @Override
    public void printCustomerReport() throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        InputStream is = getClass().getResourceAsStream(
                "/lk/ijse/teamautogms/layered/reports/customer_report_1.jrxml");
        JasperReport jr = JasperCompileManager.compileReport(is);
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn);
        JasperViewer.viewReport(jp, false);
    }
}
