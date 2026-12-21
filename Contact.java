/**
 * Contact.java
 * A single contact for the mobile app. The contact ID is set once in the
 * constructor and can't change. Every other field can be updated, but each
 * one has to pass the same checks as when the contact was created.
 */
public class Contact {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 10;
    private static final int PHONE_LENGTH = 10;
    private static final int MAX_ADDRESS_LENGTH = 30;

    // final so the ID can never be updated after the contact is made
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        this.contactId = validateLength(contactId, MAX_ID_LENGTH, "Contact ID");
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        this.firstName = validateLength(firstName, MAX_NAME_LENGTH, "First name");
    }

    public void setLastName(String lastName) {
        this.lastName = validateLength(lastName, MAX_NAME_LENGTH, "Last name");
    }

    // phone has to be exactly 10 digits, nothing else
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{" + PHONE_LENGTH + "}")) {
            throw new IllegalArgumentException("Phone must be exactly 10 digits");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = validateLength(address, MAX_ADDRESS_LENGTH, "Address");
    }

    // shared check for every text field: not null and not too long
    private static String validateLength(String value, int maxLength, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " can't be null");
        }
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(
                    fieldName + " can't be longer than " + maxLength + " characters");
        }
        return value;
    }
}
