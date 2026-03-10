package dto;

public class VehicleDTO {
    private int carId;
    private String carNum;
    private String carModel;
    private String carCompany;
    private String manufacturedYear;
    private int customerId;

    public VehicleDTO() {}

    public VehicleDTO(String carNum, String carModel, String carCompany, String manufacturedYear, int customerId) {
        this.carNum = carNum;
        this.carModel = carModel;
        this.carCompany = carCompany;
        this.manufacturedYear = manufacturedYear;
        this.customerId = customerId;
    }

    public VehicleDTO(int carId, String carNum, String carModel, String carCompany, String manufacturedYear, int customerId) {
        this.carId = carId;
        this.carNum = carNum;
        this.carModel = carModel;
        this.carCompany = carCompany;
        this.manufacturedYear = manufacturedYear;
        this.customerId = customerId;
    }

    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }

    public String getCarNum() { return carNum; }
    public void setCarNum(String carNum) { this.carNum = carNum; }

    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }

    public String getCarCompany() { return carCompany; }
    public void setCarCompany(String carCompany) { this.carCompany = carCompany; }

    public String getManufacturedYear() { return manufacturedYear; }
    public void setManufacturedYear(String manufacturedYear) { this.manufacturedYear = manufacturedYear; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    @Override
    public String toString() {
        return "VehicleDTO{carId=" + carId + ", carNum='" + carNum + "', carModel='" + carModel +
               "', carCompany='" + carCompany + "', manufacturedYear='" + manufacturedYear +
               "', customerId=" + customerId + "}";
    }
}
