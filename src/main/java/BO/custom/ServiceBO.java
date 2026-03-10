package BO.custom;

import BO.SuperBO;
import dto.ServiceDTO;
import java.util.List;

public interface ServiceBO extends SuperBO {
    boolean saveServiceWithTransaction(ServiceDTO dto, int usedQty) throws Exception;
    boolean updateService(ServiceDTO dto) throws Exception;
    boolean deleteService(String id) throws Exception;
    ServiceDTO searchService(String id) throws Exception;
    List<ServiceDTO> getAllServices() throws Exception;
    void printServiceReport() throws Exception;
}
