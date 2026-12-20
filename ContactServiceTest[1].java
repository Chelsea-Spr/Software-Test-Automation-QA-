package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("C001", "Jane", "Doe", "1234567890", "123 Main St");
    }

    @Test
    void testContactValidation() {
        assertEquals("C001", contact.getContactId());
        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());

        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Jane", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "Jane", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", null, "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "12345678901", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", null, "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "12345678901", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "Doe", null, "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "Doe", "123456789", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "Doe", "12345678901", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "Doe", "12345abc90", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "Doe", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C002", "Jane", "Doe", "1234567890", "1234567890123456789012345678901"));
    }

    @Test
    void testServiceOperations() {
        service.addContact(contact);
        assertEquals(contact, service.getContact("C001"));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact));

        service.updateFirstName("C001", "Janet");
        assertEquals("Janet", service.getContact("C001").getFirstName());

        service.updateLastName("C001", "Roe");
        assertEquals("Roe", service.getContact("C001").getLastName());

        service.updatePhone("C001", "5551234567");
        assertEquals("5551234567", service.getContact("C001").getPhone());

        service.updateAddress("C001", "789 Pine Rd");
        assertEquals("789 Pine Rd", service.getContact("C001").getAddress());

        service.deleteContact("C001");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("C001"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("C001"));
    }
}