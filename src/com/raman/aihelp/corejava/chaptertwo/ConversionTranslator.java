package com.raman.aihelp.corejava.chaptertwo;

public class ConversionTranslator {

    public static void main(String[] args) {

        int a = 100;

        // TODO 1: Explicit boxing
        Integer b = Integer.valueOf(a);

        // TODO 2: Determine whether conversion is required
        Integer c = b;

        // TODO 3: Explicit unboxing and widening
        long d = (long) c.intValue();

        // TODO 4: Boxing and reference widening
        Object e = (Object) Integer.valueOf(a);

        // TODO 5: Explicit arithmetic conversions
        Integer f = Integer.valueOf(b.intValue() + c.intValue());

        // TODO 6: Explicit unboxing
        int g = f.intValue();

        System.out.println(g);
    }
}