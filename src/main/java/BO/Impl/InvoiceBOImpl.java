package BO.impl;

import BO.custom.InvoiceBO;
import dao.DAOFactory;
import dao.custom.InvoiceDAO;
import dto.InvoiceDTO;
import entity.Invoice;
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

public class InvoiceBOImpl implements InvoiceBO {

    private final InvoiceDAO invoiceDAO =
            (InvoiceDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVOICE);

    private Invoice toEntity(InvoiceDTO dto) {
        return new Invoice(dto.getInvoiceId(), dto.getServiceId(),
                dto.getItemId(), dto.getInvoiceDate());
    }

    private InvoiceDTO toDTO(Invoice invoice) {
        return new InvoiceDTO(invoice.getInvoiceId(), invoice.getServiceId(),
                invoice.getItemId(), invoice.getInvoiceDate());
    }

    @Override
    public boolean saveInvoice(InvoiceDTO dto) throws Exception {
        return invoiceDAO.save(toEntity(dto));
    }

    @Override
    public boolean updateInvoice(InvoiceDTO dto) throws Exception {
        return invoiceDAO.update(toEntity(dto));
    }

    @Override
    public boolean deleteInvoice(int id) throws Exception {
        return invoiceDAO.delete(id);
    }

    @Override
    public InvoiceDTO searchInvoice(int id) throws Exception {
        Invoice invoice = invoiceDAO.search(id);
        return invoice == null ? null : toDTO(invoice);
    }

    @Override
    public List<InvoiceDTO> getAllInvoices() throws Exception {
        List<InvoiceDTO> dtoList = new ArrayList<>();
        for (Invoice invoice : invoiceDAO.getAll()) dtoList.add(toDTO(invoice));
        return dtoList;
    }

    @Override
    public boolean isServiceInvoiced(int serviceId) throws Exception {
        return invoiceDAO.isServiceInvoiced(serviceId);
    }

    @Override
    public void printInvoiceReport() throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        InputStream is = getClass().getResourceAsStream(
                "/lk/ijse/teamautogms/layered/reports/Invoice_report.jrxml");
        JasperReport jr = JasperCompileManager.compileReport(is);
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn);
        JasperViewer.viewReport(jp, false);
    }
}
