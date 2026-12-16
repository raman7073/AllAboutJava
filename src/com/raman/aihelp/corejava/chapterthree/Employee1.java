package com.raman.aihelp.corejava.chapterthree;

class Employee1 {

    int id;

    Employee1(int id) {
        this.id = id;
    }

    public static void main(String[] args) {
        Employee1 a = new Employee1(101);
        Employee1 b = new Employee1(101);
        Employee1 c = a;
        Employee1 d = b;

        c.id = 202;
        System.out.println(a == b);       // A
        System.out.println(a == c);       // B
        System.out.println(b == d);       // C
        System.out.println(a.equals(b)); // D
        System.out.println(a.equals(c)); // E
        System.out.println(a.id);        // F
        System.out.println(b.id);        // G
        System.out.println(d.id);        // H
    }
}

