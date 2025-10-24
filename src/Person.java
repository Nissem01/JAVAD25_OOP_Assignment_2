public class Person {

    private String name;
    private String address;
    private String email;
    private String birthDate;
    private String membershipDate;
    private String lastPaid;
    private String membershipType;

    public Person(String name, String address, String email, String birthDate, String membershipDate, String lastPaid, String membershipType) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.birthDate = birthDate;
        this.membershipDate = membershipDate;
        this.lastPaid = lastPaid;
        this.membershipType = membershipType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getLastPaid() {
        return lastPaid;
    }

    public void setLastPaid(String lastPaid) {
        this.lastPaid = lastPaid;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public String getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(String membershipDate) {
        this.membershipDate = membershipDate;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }
}
