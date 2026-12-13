package com.raman.aihelp.corejava.chaptertwo;

class SafeNumericConverter {

    public static byte toByte(Integer value) {

        // TODO 1:
        // Validate that the wrapper is not null.
        if (value == null) {
            throw new IllegalArgumentException(
                    "Value cannot be null");
        }


        // TODO 2:
        // Extract its primitive value.
        int val = value.intValue();

        // TODO 3:
        // Validate that the value is representable
        // by a byte.
        if (val < Byte.MIN_VALUE || val > Byte.MAX_VALUE) {
            throw new IllegalArgumentException(
                    "Value outside byte range: " + val);
        }

        // TODO 4:
        // Perform the safe narrowing conversion.
        return (byte) val;
    }

    public static void main(String[] args) {
        System.out.println(toByte(Integer.valueOf(18)));
        // A
        byte a = (byte) 130;
        System.out.println(a);

        // B
        byte b = (byte) 256;
        System.out.println(b);

        // C
        byte c = (byte) -129;
        System.out.println(c);

        // D
        Integer d = 258;
        byte result = d.byteValue();
        System.out.println(result);

        // E
        // byte e = 128;

        // F
        byte f = SafeNumericConverter.toByte(128);
        System.out.println(f);
    }
}