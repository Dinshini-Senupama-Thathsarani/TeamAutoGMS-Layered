package BO.custom;

import BO.SuperBO;
import dto.VehicleDTO;
import java.util.List;

public interface VehicleBO extends SuperBO {
    boolean saveVehicle(VehicleDTO dto) throws Exception;
    boolean updateVehicle(VehicleDTO dto) throws Exception;
    boolean deleteVehicle(String id) throws Exception;
    VehicleDTO searchVehicle(String id) throws Exception;
    List<VehicleDTO> getAllVehicles() throws Exception;
}
