package org.example;

import lombok.Data;
import java.util.Locale;

@Data
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public Address(int StreetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = StreetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase(Locale.ROOT);
        }
    }
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }
        for (int i = 0; i < postalCode.length(); i += 2) {
            char letter = postalCode.charAt(i);
            char digit = postalCode.charAt(i + 1);

            boolean isLetter = (letter >= 'A' && letter <= 'Z') || (letter >= 'a' && letter <= 'z');
            boolean isDigit = digit >= '0' && digit <= '9';
            if (!isLetter || !isDigit) {
                return false;
            }
        }
        return true;
    }
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase(Locale.ROOT);
        }
    }
}
