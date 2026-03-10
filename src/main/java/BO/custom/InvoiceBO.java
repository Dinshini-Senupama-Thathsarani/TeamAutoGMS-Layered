package BO.custom;

import BO.SuperBO;
import dto.InvoiceDTO;
import java.util.List;
import net.sf.jasperreports.engine.JRException;

public interface InvoiceBO extends SuperBO {
    boolean saveInvoice(InvoiceDTO dto) throws Exception;
    boolean updateInvoice(InvoiceDTO dto) throws Exception;
    boolean deleteInvoice(int id) throws Exception;
    InvoiceDTO searchInvoice(int id) throws Exception;
    List<InvoiceDTO> getAllInvoices() throws Exception;
    boolean isServiceInvoiced(int serviceId) throws Exception;
    void printInvoiceReport() throws Exception;
}
