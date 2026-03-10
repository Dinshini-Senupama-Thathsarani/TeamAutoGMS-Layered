package dto;

import java.time.LocalDate;

public class ServiceDTO {
    private int serviceId;
    private String serviceType;
    private String serviceDesc;
    private String serviceStatus;
    private int carId;
    private int userId;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate estimatedCompletion;
    private int itemId;

    public ServiceDTO() {}

    public ServiceDTO(String serviceType, String serviceDesc, String serviceStatus, int carId, int userId,
                      LocalDate startDate, LocalDate endDate, LocalDate estimatedCompletion, int itemId) {
        this.serviceType = serviceType; this.serviceDesc = serviceDesc;
        this.serviceStatus = serviceStatus; this.carId = carId; this.userId = userId;
        this.startDate = startDate; this.endDate = endDate;
        this.estimatedCompletion = estimatedCompletion; this.itemId = itemId;
    }

    public ServiceDTO(int serviceId, String serviceType, String serviceDesc, String serviceStatus, int carId, int userId,
                      LocalDate startDate, LocalDate endDate, LocalDate estimatedCompletion, int itemId) {
        this.serviceId = serviceId; this.serviceType = serviceType; this.serviceDesc = serviceDesc;
        this.serviceStatus = serviceStatus; this.carId = carId; this.userId = userId;
        this.startDate = startDate; this.endDate = endDate;
        this.estimatedCompletion = estimatedCompletion; this.itemId = itemId;
    }

    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getServiceDesc() { return serviceDesc; }
    public void setServiceDesc(String serviceDesc) { this.serviceDesc = serviceDesc; }
    public String getServiceStatus() { return serviceStatus; }
    public void setServiceStatus(String serviceStatus) { this.serviceStatus = serviceStatus; }
    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public LocalDate getEstimatedCompletion() { return estimatedCompletion; }
    public void setEstimatedCompletion(LocalDate estimatedCompletion) { this.estimatedCompletion = estimatedCompletion; }
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
}
