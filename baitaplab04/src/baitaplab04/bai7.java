public class bai7 {
    private String id;
    private String name;
    private Address address;

    public bai7(String id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: "
                + address.getStreet() + ", "
                + address.getCity());
    }

    // ===== HÀM MAIN =====
    public static void main(String[] args) {
        Address ad = new Address("Tran Phu", "Ha Noi");
        bai7 sv = new bai7("SV01", "Dung", ad);
        sv.display();
    }
}

// ===== CLASS PHỤ (KHÔNG public) =====
class Address {
    private String street;
    private String city;

    public Address(String street, String city) {
        this.street = street;
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }
}
