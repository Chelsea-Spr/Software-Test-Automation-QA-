package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testValidContactCreation() {
        Contact contact = new Contact("C001", "Jane", "Doe", "1234567890", "123 Main St");
        assertEquals("C001", contact.getContactId());
        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Jane", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "Jane", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void testFirstNameValidation() {
        Contact contact = new Contact("C001", "Jane", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", null, "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "12345678901", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("12345678901"));
        contact.setFirstName("Janet");
        assertEquals("Janet", contact.getFirstName());
    }

    @Test
    void testLastNameValidation() {
        Contact contact = new Contact("C001", "Jane", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", null, "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "12345678901", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        contact.setLastName("Roe");
        assertEquals("Roe", contact.getLastName());
    }

    @Test
    void testPhoneValidation() {
        Contact contact = new Contact("C001", "Jane", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "Doe", null, "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "Doe", "123456789", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "Doe", "12345678901", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "Doe", "12345abc90", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345abc90"));
        contact.setPhone("5551234567");
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    void testAddressValidation() {
        Contact contact = new Contact("C001", "Jane", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "Doe", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () -> new Contact("C001", "Jane", "Doe", "1234567890", "1234567890123456789012345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("1234567890123456789012345678901"));
        contact.setAddress("789 Pine Rd");
        assertEquals("789 Pine Rd", contact.getAddress());
    }
}