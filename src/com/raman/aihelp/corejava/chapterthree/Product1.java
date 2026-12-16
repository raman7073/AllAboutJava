package com.raman.aihelp.corejava.chapterthree;

final class Product1 {

    int id;

    Product1(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Product1)) {
            return false;
        }

        Product1 other = (Product1) obj;

        return this.id == other.id;
    }

    public static void main(String[] args) {
        Product1 p1 = new Product1(10);
        Product1 p2 = new Product1(10);

        Object o1 = p1;
        Object o2 = p2;

        System.out.println(p1.equals(p2));   // A
        System.out.println(p1.equals(o2));   // B
        System.out.println(o1.equals(p2));   // C
        System.out.println(o1.equals(o2));   // D
        System.out.println(o1 == o2);        // E
        System.out.println(o1.equals(null));// F
        System.out.println(o1.equals(10));  // G
    }
}
