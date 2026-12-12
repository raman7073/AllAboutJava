package com.raman.aihelp.corejava.chaptertwo;
/*

Primitive and reference types describe the kinds of values variables
contain, not necessarily their physical memory locations.
Local variables conceptually belong to method frames,
whereas instance fields belong to their containing objects.
Therefore, both primitive values and reference values can exist inside heap objects.
The JVM may further optimize their physical representation.

*/

class Employee {

    int id;
    boolean active;
    double salary;
    String name;
    Employee manager;
}

public class PrimitiveMemoryLab {

    public static void main(String[] args) {

        // TODO 1:
        // Create an Employee object.
        Employee employee = new Employee();

        // TODO 2:
        // Print all five default field values.
        System.out.println(employee.id);
        System.out.println(employee.active);
        System.out.println(employee.salary);
        System.out.println(employee.name);
        System.out.println(employee.manager);

        // TODO 3:
        // Create an int array of length 3.
        int[] aar = new int[3];


        // TODO 4:
        // Create an Employee array of length 3.
        // Do not initialize its elements.

        Employee[] employee1 = new Employee[3];
        // TODO 5:
        // Print the first element of each array.

        System.out.println(aar[0]);
        System.out.println(employee1[0]);
        // TODO 6:
        // Initialize only the first Employee
        // array element with a new Employee.
        employee1[0] = new Employee();

        // TODO 7:
        // Print whether the remaining two
        // Employee array elements are null.
        System.out.println(employee1[1]);
        System.out.println(employee1[2]);
    }
}
