package BO.impl;

import BO.custom.ServiceBO;
import dao.DAOFactory;
import dao.custom.ServiceDAO;
import dto.ServiceDTO;
import entity.Service;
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

public class ServiceBOImpl implements ServiceBO {

    private final ServiceDAO serviceDAO =
            (ServiceDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SERVICE);

    private Service toEntity(ServiceDTO dto) {
        return new Service(dto.getServiceId(), dto.getServiceType(), dto.getServiceDesc(),
            dto.getServiceStatus(), dto.getCarId(), dto.getUserId(),
            dto.getStartDate(), dto.getEndDate(), dto.getEstimatedCompletion(), dto.getItemId());
    }

    private ServiceDTO toDTO(Service s) {
        return new ServiceDTO(s.getServiceId(), s.getServiceType(), s.getServiceDesc(),
            s.getServiceStatus(), s.getCarId(), s.getUserId(),
            s.getStartDate(), s.getEndDate(), s.getEstimatedCompletion(), s.getItemId());
    }

    @Override
    public boolean saveServiceWithTransaction(ServiceDTO dto, int usedQty) throws Exception {
        return serviceDAO.saveServiceWithTransaction(toEntity(dto), usedQty);
    }

    @Override
    public boolean updateService(ServiceDTO dto) throws Exception {
        return serviceDAO.update(toEntity(dto));
    }

    @Override
    public boolean deleteService(String id) throws Exception {
        return serviceDAO.delete(id);
    }

    @Override
    public ServiceDTO searchService(String id) throws Exception {
        Service s = serviceDAO.search(id);
        return s == null ? null : toDTO(s);
    }

    @Override
    public List<ServiceDTO> getAllServices() throws Exception {
        List<ServiceDTO> dtoList = new ArrayList<>();
        for (Service s : serviceDAO.getAll()) dtoList.add(toDTO(s));
        return dtoList;
    }

    @Override
    public void printServiceReport() throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        InputStream is = getClass().getResourceAsStream(
                "/lk/ijse/teamautogms/layered/reports/Service_report.jrxml");
        if (is == null) throw new Exception("Report file not found!");
        JasperReport jr = JasperCompileManager.compileReport(is);
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn);
        JasperViewer.viewReport(jp, false);
    }
}
