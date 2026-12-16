package com.raman.aihelp.corejava.chapterthree;


import java.util.Objects;

public class EmployeeAnalyzer {

    static class Employee {

        int id;

        Employee(int id) {
            this.id = id;
        }
    }

    public static int countDistinctReferences(
            Employee[] employees) {

        // TODO:
        // Count distinct object identities.
        // Use nested loops and reference comparison.
        Objects.requireNonNull(employees, "employees must not be null");

        int count = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                continue;
            }

            boolean seenLater = false;
            for (int j = i + 1; j < employees.length; j++) {
                if (employees[i] == employees[j]) {
                    seenLater = true;
                    break;
                }
            }

            if (!seenLater) {
                count++;
            }
        }

        return count;
    }

    public static int countDistinctEmployeeIds(
            Employee[] employees) {

        // TODO:
        // Count distinct employee IDs.
        // Use nested loops and numeric comparison.
        Objects.requireNonNull(employees, "employees must not be null");

        int count = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                continue;
            }

            boolean seenLater = false;
            for (int j = i + 1; j < employees.length; j++) {
                if (employees[j] != null && employees[i].id == employees[j].id) {
                    seenLater = true;
                    break;
                }
            }

            if (!seenLater) {
                count++;
            }
        }

        return count;
    }

    static void main(String[] args) {
        Employee a = new Employee(101);
        Employee b = new Employee(101);
        Employee c = new Employee(102);

        Employee[] employees = {a, b, a, c, b};
        System.out.println(EmployeeAnalyzer.countDistinctEmployeeIds(employees));
        System.out.println(EmployeeAnalyzer.countDistinctReferences(employees));
    }
}

/*
    1. Outer Loop Invariant (i loop)
Let n = employees.length.

For countDistinctReferences:

Before iteration i (where 0 <= i <= n), count equals the exact number of distinct non-null object references whose last occurrence in employees lies within the processed prefix employees[0 .. i - 1] (meaning they appear in 0 .. i - 1 and do not appear anywhere in employees[i .. n - 1]).

For countDistinctEmployeeIds:

Before iteration i (where 0 <= i <= n), count equals the exact number of distinct employee IDs (among non-null Employee elements) whose last occurrence in employees lies within employees[0 .. i - 1].

2. Inner Loop Invariant (j loop)
Before iteration j (where i + 1 <= j <= n), seenLater is true if and only if there exists at least one index k (i + 1 <= k < j) such that employees[k] matches employees[i] (by == for references, or employees[k] != null && employees[k].id == employees[i].id for IDs).



TC = O(n^2)

 */

