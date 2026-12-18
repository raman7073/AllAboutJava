package com.raman.aihelp.corejava.chapterfour;

import java.util.Objects;

public final class ShippingAddress {

    private final String city;

    private final String street;

    private final String postalCode;

    public ShippingAddress(
            String city,
            String street,
            String postalCode) {

        // TODO 1:
        // Initialize all fields.
        this.city = city;
        this.street = street;
        this.postalCode = postalCode;
    }

    @Override
    public boolean equals(Object obj) {

        // TODO 2:
        // Implement contract-compliant,
        // null-safe logical equality.
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShippingAddress)) {
            return false;
        }
        ShippingAddress other = (ShippingAddress) obj;
        return Objects.equals(this.city, other.city) &&
                Objects.equals(this.postalCode, other.postalCode) &&
                Objects.equals(this.street, other.street);

    }

    @Override
    public int hashCode() {

        // TODO 3:
        // Implement contract-compliant,
        // null-safe hashing.//If millions of addresses belong to the same city, hashing only the city will produce excessive collisions.
    

        int result = Objects.hashCode(city);

        result = 31 * result
                + Objects.hashCode(postalCode);

        result = 31 * result
                + Objects.hashCode(street);

        return result;


    }
}
