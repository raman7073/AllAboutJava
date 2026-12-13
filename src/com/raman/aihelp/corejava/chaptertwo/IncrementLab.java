package com.raman.aihelp.corejava.chaptertwo;

/*
An Integer object is immutable. When we increment an Integer variable, Java extracts its primitive value through unboxing,
performs arithmetic, boxes the resulting value and reassigns the variable to the resulting reference.
The original Integer object remains unchanged, and other variables referencing that object are unaffected.
 */
public class IncrementLab {

    public static void main(String[] args) {

        Integer a = 100;

        Integer b = a;

        Integer c = a++;

        Integer d = ++b;

        c += 20;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}
/*
Initial state:

a:100
b:100
c:
d:

After a++:

a:101
b:100
c:100
d:

After ++b:

a:101
b:101
c:100
d:101

After c += 20:

a:101
b:101
c:120
d:101
 */