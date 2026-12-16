package com.raman.aihelp.corejava.chapterthree;

final class Product {

    int id;

    Product(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Product)) {
            return false;
        }

        Product other = (Product) obj;

        return this.id == other.id;
    }

    static void main(String[] args) {
        Product p1 = new Product(10);
        Product p2 = new Product(10);

        Object o1 = p1;
        Object o2 = p2;
        p1.equals(p2);   // A ->  true
        p1.equals(o2);   // B -> true
        o1.equals(p2);   // C  -> true
        o1.equals(o2);   // D  -> true
        System.out.println(o1 == o2);        // E -> false
        o1.equals(null); // F -> false
        o1.equals(10);   // G -> false
    }
}
/*

| Q | Expression | Compile-time selected method | Runtime implementation | Output |
|---|---|---|---|---|
| A | `p1.equals(p2)` | `Product.equals(Object)` | `Product.equals(Object)` | true |
| B | `p1.equals(o2)` | `Product.equals(Object)` | `Product.equals(Object)` | true |
| C | `o1.equals(p2)` | `Object.equals(Object)` | `Product.equals(Object)` | true |
| D | `o1.equals(o2)` | `Object.equals(Object)` | `Product.equals(Object)` | true |
| E | `o1 == o2` | No method | Reference comparison | false |
| F | `o1.equals(null)` | `Object.equals(Object)` | `Product.equals(Object)` | false |
| G | `o1.equals(10)` | `Object.equals(Object)` | `Product.equals(Object)` | false |
 */