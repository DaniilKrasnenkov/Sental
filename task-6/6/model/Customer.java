package model;

public class Customer {
    private static int nextid=1;
    private final int id;
    private String fullname;
    private String address;
    private String phone;

    public Customer(String fullname, String address) {
        this(fullname, address, "");
    }

    public Customer(String fullname, String address, String phone) {
        this(nextid, fullname, address, phone);
    }

    public Customer(int id, String fullname, String address, String phone) {
        this.id = id;
        nextid = Math.max(nextid, id + 1);
        update(fullname, address, phone);
    }

    public int getId() {
        return id;
    }

    public void update(String fullname, String address, String phone) {
        this.fullname = fullname;
        this.address = address;
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFullname() {
        return fullname;
    }

    public String getAddress() {
        return address;
    }
}
