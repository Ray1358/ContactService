package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testContactCreation() {

        Contact contact = new Contact(
                "12345",
                "Ramon",
                "Baez",
                "5085551234",
                "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("Ramon", contact.getFirstName());
        assertEquals("Baez", contact.getLastName());
        assertEquals("5085551234", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345678901",
                        "Ramon",
                        "Baez",
                        "5085551234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        null,
                        "Ramon",
                        "Baez",
                        "5085551234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "RamonRamonR",
                        "Baez",
                        "5085551234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        null,
                        "Baez",
                        "5085551234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "BaezBaezBae",
                        "5085551234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        null,
                        "5085551234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "Baez",
                        "12345",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "Baez",
                        "12345678901",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "Baez",
                        "508ABC1234",
                        "123 Main Street"
                )
        );
    }

    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "Baez",
                        null,
                        "123 Main Street"
                )
        );
    }

    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "Baez",
                        "5085551234",
                        "This address is definitely longer than thirty characters"
                )
        );
    }

    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(
                        "12345",
                        "Ramon",
                        "Baez",
                        "5085551234",
                        null
                )
        );
    }

    @Test
    void testSetFirstName() {

        Contact contact = createContact();

        contact.setFirstName("John");

        assertEquals("John", contact.getFirstName());
    }

    @Test
    void testSetLastName() {

        Contact contact = createContact();

        contact.setLastName("Smith");

        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void testSetPhone() {

        Contact contact = createContact();

        contact.setPhone("6175554321");

        assertEquals("6175554321", contact.getPhone());
    }

    @Test
    void testSetAddress() {

        Contact contact = createContact();

        contact.setAddress("456 Main Street");

        assertEquals("456 Main Street", contact.getAddress());
    }

    private Contact createContact() {
        return new Contact(
                "12345",
                "Ramon",
                "Baez",
                "5085551234",
                "123 Main Street"
        );
    }
}