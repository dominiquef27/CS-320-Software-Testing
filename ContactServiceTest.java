import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * ContactServiceTest.java
 * Checks adding, deleting, and updating contacts by ID.
 */
public class ContactServiceTest {

    private ContactService service;

    // fresh service with one contact before every test
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        service.addContact(new Contact("C1", "Dom", "Fletcher", "2055551234", "123 Main St"));
    }

    @Test
    public void addsContactWithUniqueId() {
        Contact contact = new Contact("C2", "Ash", "Lee", "2055550000", "9 Elm St");
        service.addContact(contact);
        assertSame(contact, service.getContact("C2"));
    }

    @Test
    public void rejectsDuplicateId() {
        Contact duplicate = new Contact("C1", "Ash", "Lee", "2055550000", "9 Elm St");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }

    @Test
    public void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    public void deletesContactById() {
        service.deleteContact("C1");
        assertNull(service.getContact("C1"));
    }

    @Test
    public void deleteFailsForMissingId() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NOPE"));
    }

    @Test
    public void updatesFirstName() {
        service.updateFirstName("C1", "Dominique");
        assertEquals("Dominique", service.getContact("C1").getFirstName());
    }

    @Test
    public void updatesLastName() {
        service.updateLastName("C1", "Smith");
        assertEquals("Smith", service.getContact("C1").getLastName());
    }

    @Test
    public void updatesPhone() {
        service.updatePhone("C1", "2565559876");
        assertEquals("2565559876", service.getContact("C1").getPhone());
    }

    @Test
    public void updatesAddress() {
        service.updateAddress("C1", "456 Oak Ave");
        assertEquals("456 Oak Ave", service.getContact("C1").getAddress());
    }

    @Test
    public void updateFailsForMissingId() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("NOPE", "Dom"));
    }

    @Test
    public void updateStillValidatesFields() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C1", "abc"));
        assertEquals("2055551234", service.getContact("C1").getPhone());
    }
}
