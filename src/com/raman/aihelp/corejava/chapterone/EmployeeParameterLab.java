package com.raman.aihelp.corejava.chapterone;


//concept 3.1.4

public class EmployeeParameterLab {

    static void updateId(Employee employee, int newId) {

        // TODO 1:
        // Modify the existing Employee object.
        employee.id = newId;

    }

    static Employee replaceEmployee(
            Employee employee, int newId) {

        // TODO 2:
        // Create and return a new Employee.
        // Do not modify the original Employee.
        employee = new Employee(newId);

        return employee;
    }

    public static void main(String[] args) {

        Employee employee = new Employee(101);

        updateId(employee, 202);

        Employee replacement =
                replaceEmployee(employee, 303);

        System.out.println(employee.id);
        System.out.println(replacement.id);
    }
}
