package dao.custom;

import dao.CrudDAO;
import entity.Invoice;
import java.sql.SQLException;

public interface InvoiceDAO extends CrudDAO<Invoice, Integer> {
    // Invoice-specific: check if a service already has an invoice
    boolean isServiceInvoiced(int serviceId) throws SQLException;
}
