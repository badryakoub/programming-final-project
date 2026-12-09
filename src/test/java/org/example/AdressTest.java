package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void checksThePostalCodeFormat() {
        assertTrue(Address.isPostalCodeValid("h2x1y4"));
        assertFalse(Address.isPostalCodeValid("H2X 1Y4"));
        assertFalse(Address.isPostalCodeValid("12X1Y4"));
        assertFalse(Address.isPostalCodeValid("H2X1YA"));
        assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    void storesAValidAddressAndChecksUpdates() {
        Address address = new Address(10, "Main", "Montreal",
                Province.QC, "h2x1y4");

        assertEquals(10, address.getStreetNo());
        assertEquals("Main", address.getStreet());
        assertEquals("Montreal", address.getCity());
        assertEquals(Province.QC, address.getProvince());
        assertEquals("H2X1Y4", address.getPostalCode());

        address.setPostalCode("wrong");
        assertEquals("H2X1Y4", address.getPostalCode());

        address.setPostalCode("k1a0b1");
        assertEquals("K1A0B1", address.getPostalCode());
    }

    @Test
    void invalidPostalCodeLeavesAddressFieldsAtTheirDefaults() {
        Address address = new Address(10, "Main", "Montreal",
                Province.QC, "123");

        assertEquals(0, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }
}