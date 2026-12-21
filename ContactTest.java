import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * ContactTest.java
 * Checks every Contact requirement, including the edge cases right at
 * each length limit.
 */
public class ContactTest {

    private Contact validContact() {
        return new Contact("1234567890", "Dom", "Fletcher", "2055551234", "123 Main St");
    }

    @Test
    public void createsContactWithValidFields() {
        Contact contact = validContact();
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Dom", contact.getFirstName());
        assertEquals("Fletcher", contact.getLastName());
        assertEquals("2055551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // contact ID: required, max 10 characters
    @Test
    public void contactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "Dom", "Fletcher", "2055551234", "123 Main St"));
    }

    @Test
    public void contactIdCannotBeLongerThanTen() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "Dom", "Fletcher", "2055551234", "123 Main St"));
    }

    // first name: required, max 10 characters
    @Test
    public void firstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", null, "Fletcher", "2055551234", "123 Main St"));
    }

    @Test
    public void firstNameCannotBeLongerThanTen() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dominiqueee", "Fletcher", "2055551234", "123 Main St"));
    }

    @Test
    public void firstNameCanBeExactlyTen() {
        Contact contact = new Contact("1", "Dominiquee", "Fletcher", "2055551234", "123 Main St");
        assertEquals("Dominiquee", contact.getFirstName());
    }

    // last name: required, max 10 characters
    @Test
    public void lastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", null, "2055551234", "123 Main St"));
    }

    @Test
    public void lastNameCannotBeLongerThanTen() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcherson", "2055551234", "123 Main St"));
    }

    // phone: required, exactly 10 digits
    @Test
    public void phoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcher", null, "123 Main St"));
    }

    @Test
    public void phoneCannotBeShorterThanTen() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcher", "205555123", "123 Main St"));
    }

    @Test
    public void phoneCannotBeLongerThanTen() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcher", "20555512345", "123 Main St"));
    }

    @Test
    public void phoneMustBeDigitsOnly() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcher", "205-555-12", "123 Main St"));
    }

    // address: required, max 30 characters
    @Test
    public void addressCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcher", "2055551234", null));
    }

    @Test
    public void addressCannotBeLongerThanThirty() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Dom", "Fletcher", "2055551234",
                        "1234 Really Long Street Name Rd"));
    }

    @Test
    public void addressCanBeExactlyThirty() {
        Contact contact = new Contact("1", "Dom", "Fletcher", "2055551234",
                "123456789012345678901234567890");
        assertEquals(30, contact.getAddress().length());
    }

    // setters use the same rules as the constructor
    @Test
    public void settersUpdateValidValues() {
        Contact contact = validContact();
        contact.setFirstName("Dominique");
        contact.setLastName("Smith");
        contact.setPhone("2565559876");
        contact.setAddress("456 Oak Ave");
        assertEquals("Dominique", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("2565559876", contact.getPhone());
        assertEquals("456 Oak Ave", contact.getAddress());
    }

    @Test
    public void settersRejectInvalidValues() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Fletcherson"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }
}
