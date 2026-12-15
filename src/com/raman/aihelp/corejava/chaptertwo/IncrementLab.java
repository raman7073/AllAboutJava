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

        Integer at = 65537;

        System.out.println(at.byteValue());
        System.out.println(at.shortValue());
        System.out.println(at.intValue());
        System.out.println(at);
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

/*

  A. Output : 200
              101
              100

     Reason: Initially a,b,c has a reference of 100
     then a has reference of 200 after reassignment.
     and after b++ , b is reassigned to 101 wrapper
  B. Output : 50
     value of update is reassigned to reference of 150.
     value of main is still assigned to reference of 50
  C. Output : 30
         line 1 boxing
         line 2 boxing
         line 3 unboxing then addition then primitive widening
  D: Output:  -128
          line 1 Boxing
          unboxing ,addition then overflow,then reassignment
  E: 1 - 10 is boxed to Integer wrapper so assing to Long will not be valid
     2 - 10 will be unboxed then primitive widen is valid
     3. Boxing and reference widening is valid
  F: ternary operation will triger unboxing,so nullpointerexception
  G: map has 10 mapped to null explicitly,so it will throw NullPointerException
  H: 1- test(long) will be selected in phase 1 due to strict invocation and fixed arg
     2- test(Integer) will be selected in phase 2 due to loose invocation allowed
     3- test(long)
     4- test(Integer) as Integer is more specific then object

  I: Output : Inactive
     Reason: active ref will be compared to null ,valid and short cicruit evauation happens and it won't check ther statement
  J: Output : 1
              1
              65537
              65537
     Reason : a.byteValue will discard first 24 bits
              a.shortValue will discard first 16 bits
              a.intvalue will  unbox
              sout will accept a
 */