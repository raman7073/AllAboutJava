package com.raman.aihelp.corejava.chapterthree;

class Product2 {

    int id;

    Product2(int id) {
        this.id = id;
    }

    public boolean equals(Product2 other) {
        return other != null
                && this.id == other.id;
    }

    public static void main(String[] args) {
        Product2 p1 = new Product2(10);
        Product2 p2 = new Product2(10);

        Object o1 = p1;
        Object o2 = p2;
        System.out.println(p1.equals(p2)); // A
        System.out.println(p1.equals(o2)); // B
        System.out.println(o1.equals(p2)); // C
        System.out.println(o1.equals(o2)); // D
        System.out.println(o1.equals(p1)); // E
        System.out.println(p1 == o1);      // F
    }
}
