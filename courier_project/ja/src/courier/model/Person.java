package courier.model;

public class Person {
    protected String name;
    protected String address;
    protected long   phone;

    public Person(String name, String address, long phone) {
        this.name    = name;
        this.address = address;
        this.phone   = phone;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public long getPhone() {
        return phone;
    }
}
