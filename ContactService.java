import java.util.HashMap;
import java.util.Map;

/**
 * ContactService.java
 * Stores contacts in memory (no database) and lets you add, delete,
 * and update them by contact ID.
 */
public class ContactService {

    // contact ID -> contact, so lookups and the unique ID check are fast
    private final Map<String, Contact> contacts = new HashMap<>();

    // adds a contact as long as no other contact already has that ID
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact can't be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("A contact with that ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        findContact(contactId);
        contacts.remove(contactId);
    }

    // the updatable fields: first name, last name, phone, and address.
    // The Contact setters do the validation.
    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    // returns the contact, or null if there isn't one with that ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // used by delete and update so a bad ID fails the same way everywhere
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("No contact found with ID " + contactId);
        }
        return contact;
    }
}
