package framework.models;

/**
 * POJO để lưu dữ liệu checkout được sinh từ TestDataFactory.
 */
public class CheckoutData {
    private String firstName;
    private String lastName;
    private String postalCode;

    public CheckoutData(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    @Override
    public String toString() {
        return String.format("CheckoutData{firstName='%s', lastName='%s', postalCode='%s'}", 
                firstName, lastName, postalCode);
    }
}
