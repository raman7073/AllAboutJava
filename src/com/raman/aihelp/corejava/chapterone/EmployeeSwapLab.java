package com.raman.aihelp.corejava.chapterone;

/*
Concept 3.1.4 : Java pass-by-value
Universal rule: Java always passes argument values by value.

Primitive parameter: Receives a copy of the primitive value.

Reference parameter: Receives a copy of the reference value, not a copy of the object.

Method frames: Caller variables and callee parameters are independent variables.

Object mutation: Can be observed by the caller when both references identify the same object.

Parameter reassignment: Does not change the caller's variable.

Returning a reference: Allows the caller to explicitly receive and assign a reference.

Arrays and collections: Follow the same rules as other objects.

Swap: Swapping parameters does not swap caller variables. Swapping elements of a shared array modifies that array.

Recursion: Every invocation has its own parameters. Recursive methods can communicate through returned values or shared object mutations.

Mental model: Copy the argument value, draw the new frame, follow the reference and identify the destination of each assignment.
 */
public class EmployeeSwapLab {

    static void swap(
            Employee[] employees, int i, int j) {

        // TODO:
        // Swap the Employee references stored
        // in the two array elements.
        Employee temp = employees[i];
        employees[i] = employees[j];
        employees[j] = temp;

    }

    public static void main(String[] args) {

        Employee[] employees = {
                new Employee(101),
                new Employee(202)
        };

        swap(employees, 0, 1);

        System.out.println(employees[0].id);
        System.out.println(employees[1].id);
    }
}

