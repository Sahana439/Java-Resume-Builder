 class PersonalDetails {
    private String name, email, phone, address;

    PersonalDetails(String name, String email, String phone, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

 public String toString() {
        return "Name: " + name +
               "\nEmail: " + email +
               "\nPhone: " + phone +
               "\nAddress: " + address;
    }
} 
    

