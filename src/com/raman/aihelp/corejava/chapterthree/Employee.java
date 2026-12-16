package com.raman.aihelp.corejava.chapterthree;

import java.util.Objects;

class Employee {

    private final int id;
    private String name;
    private int salary;
    // Constructor provided
    Employee(int id,String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }






    public boolean sameEmployee(Employee other) {

        // TODO:
        // Return true if both records represent
        // the same employee ID.

        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        return this.id == other.id;
    }

    public boolean hasSameDetails(Employee other) {

        // TODO:
        // Return true if ID, name and salary match.
        // Names may be null.
        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        return this.id == other.id
                && this.salary == other.salary
                && Objects.equals(this.name, other.name);
    }



}
