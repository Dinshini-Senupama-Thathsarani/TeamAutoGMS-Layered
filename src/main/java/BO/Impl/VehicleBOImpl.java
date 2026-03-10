package BO.impl;

import BO.custom.VehicleBO;
import dao.DAOFactory;
import dao.custom.VehicleDAO;
import dto.VehicleDTO;
import entity.Vehicle;
import java.util.ArrayList;
import java.util.List;

public class VehicleBOImpl implements VehicleBO {

    private final VehicleDAO vehicleDAO =
            (VehicleDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.VEHICLE);

    @Override
    public boolean saveVehicle(VehicleDTO dto) throws Exception {
        return vehicleDAO.save(new Vehicle(dto.getCarNum(), dto.getCarModel(),
                dto.getCarCompany(), dto.getManufacturedYear(), dto.getCustomerId()));
    }

    @Override
    public boolean updateVehicle(VehicleDTO dto) throws Exception {
        return vehicleDAO.update(new Vehicle(dto.getCarId(), dto.getCarNum(), dto.getCarModel(),
                dto.getCarCompany(), dto.getManufacturedYear(), dto.getCustomerId()));
    }

    @Override
    public boolean deleteVehicle(String id) throws Exception {
        return vehicleDAO.delete(id);
    }

    @Override
    public VehicleDTO searchVehicle(String id) throws Exception {
        Vehicle v = vehicleDAO.search(id);
        if (v == null) return null;
        return new VehicleDTO(v.getCarId(), v.getCarNum(), v.getCarModel(),
                v.getCarCompany(), v.getManufacturedYear(), v.getCustomerId());
    }

    @Override
    public List<VehicleDTO> getAllVehicles() throws Exception {
        List<VehicleDTO> dtoList = new ArrayList<>();
        for (Vehicle v : vehicleDAO.getAll())
            dtoList.add(new VehicleDTO(v.getCarId(), v.getCarNum(), v.getCarModel(),
                    v.getCarCompany(), v.getManufacturedYear(), v.getCustomerId()));
        return dtoList;
    }
}
