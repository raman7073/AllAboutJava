package com.raman.aihelp.corejava.chaptertwo;


public class PayrollCalculator {

    static long calculatePayroll(
            int employeeCount,
            int monthlySalary) {

        // TODO:
        // Calculate the total without
        // intermediate integer overflow.
        long result = 1L * employeeCount * monthlySalary;

        return result;
    }

    public static void main(String[] args) {

        System.out.println(
                calculatePayroll(100_000, 80_000)
        );

        System.out.println(
                calculatePayroll(50_000, 50_000)
        );

        System.out.println(
                calculatePayroll(0, 80_000)
        );
    }
}
