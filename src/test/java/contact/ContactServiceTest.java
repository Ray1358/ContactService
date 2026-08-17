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

        contact = new Contact(
                "12345",
                "Ramon",
                "Baez",
                "5085551234",
                "123 Main Street"
        );
    }

    @Test
    void testAddContact() {

        service.addContact(contact);

        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    void testDuplicateContactId() {

        service.addContact(contact);

        Contact duplicate = new Contact(
                "12345",
                "John",
                "Smith",
                "6175551234",
                "456 Main Street"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addContact(duplicate)
        );
    }

    @Test
    void testAddNullContact() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addContact(null)
        );
    }

    @Test
    void testDeleteContact() {

        service.addContact(contact);

        service.deleteContact("12345");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.getContact("12345")
        );
    }

    @Test
    void testDeleteContactNotFound() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.deleteContact("99999")
        );
    }

    @Test
    void testUpdateFirstName() {

        service.addContact(contact);

        service.updateFirstName("12345", "John");

        assertEquals(
                "John",
                service.getContact("12345").getFirstName()
        );
    }

    @Test
    void testUpdateLastName() {

        service.addContact(contact);

        service.updateLastName("12345", "Smith");

        assertEquals(
                "Smith",
                service.getContact("12345").getLastName()
        );
    }

    @Test
    void testUpdatePhone() {

        service.addContact(contact);

        service.updatePhone("12345", "6175554321");

        assertEquals(
                "6175554321",
                service.getContact("12345").getPhone()
        );
    }

    @Test
    void testUpdateAddress() {

        service.addContact(contact);

        service.updateAddress("12345", "456 Main Street");

        assertEquals(
                "456 Main Street",
                service.getContact("12345").getAddress()
        );
    }

    @Test
    void testUpdateContactNotFound() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.updateFirstName("99999", "John")
        );
    }

    @Test
    void testInvalidUpdatedFirstName() {

        service.addContact(contact);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.updateFirstName(
                        "12345",
                        "ThisNameIsTooLong"
                )
        );
    }

    @Test
    void testInvalidUpdatedPhone() {

        service.addContact(contact);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.updatePhone(
                        "12345",
                        "123"
                )
        );
    }
}