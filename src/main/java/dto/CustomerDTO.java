package dto;

public class CustomerDTO {
    private int id;
    private String name;
    private String mobile;
    private String email;
    private String address;

    public CustomerDTO() {}

    public CustomerDTO(String name, String mobile, String email, String address) {
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.address = address;
    }

    public CustomerDTO(int id, String name, String mobile, String email, String address) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.address = address;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return "CustomerDTO{id=" + id + ", name='" + name + "', mobile='" + mobile +
               "', email='" + email + "', address='" + address + "'}";
    }
}
