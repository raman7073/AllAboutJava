package com.raman.aihelp.corejava.chapterfour;

public class ShippingAddressTest {

    public static void main(String[] args) {

        ShippingAddress a =
                new ShippingAddress(
                        "Pune", null, "411001");

        ShippingAddress b =
                new ShippingAddress(
                        new String("Pune"),
                        null,
                        new String("411001"));

        ShippingAddress c =
                new ShippingAddress(
                        "Pune", "MG Road", "411001");

        ShippingAddress d =
                new ShippingAddress(
                        "Pune", null, null);

        ShippingAddress e =
                new ShippingAddress(
                        null, null, null);

        ShippingAddress f =
                new ShippingAddress(
                        null, null, null);

        ShippingAddress g = a;

        // Test 1  - > true
        System.out.println(a.equals(b));

        // Test 2  - > false
        System.out.println(a.equals(c));

        // Test 3  - > false
        System.out.println(a.equals(d));

        // Test 4  - > true
        System.out.println(e.equals(f));

        // Test 5  - > false
        System.out.println(a.equals(null));

        // Test 6  -> false
        System.out.println(a.equals("Pune"));

        // Test 7  -> true
        System.out.println(a.equals(g));

        // Test 8  - > false
        System.out.println(a == b);

        // Test 9  -> true
        System.out.println(
                a.hashCode() == b.hashCode());

        // Test 10  -> true
        System.out.println(
                e.hashCode() == f.hashCode());
    }
}
