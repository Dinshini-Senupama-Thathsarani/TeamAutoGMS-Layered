package dto;

import java.sql.Date;

public class InvoiceDTO {
    private int invoiceId;
    private int serviceId;
    private int itemId;
    private Date invoiceDate;

    public InvoiceDTO() {}

    public InvoiceDTO(int invoiceId, int serviceId, int itemId) {
        this.invoiceId = invoiceId;
        this.serviceId = serviceId;
        this.itemId = itemId;
    }

    public InvoiceDTO(int invoiceId, int serviceId, int itemId, Date invoiceDate) {
        this.invoiceId = invoiceId;
        this.serviceId = serviceId;
        this.itemId = itemId;
        this.invoiceDate = invoiceDate;
    }

    public int getInvoiceId() { return invoiceId; }
    public void setInvoiceId(int invoiceId) { this.invoiceId = invoiceId; }
    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public Date getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(Date invoiceDate) { this.invoiceDate = invoiceDate; }
}
