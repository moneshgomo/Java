package model;

import enums.City;
import enums.State;
import enums.Country;

public class Developer extends Employee {

    private String programmingLanguage;
    private double salaryPackage;

    public Developer(int employeeId, String employeeName,
                     City city, State state, Country country,
                     int yearsOfExperience, String programmingLanguage) {

        super(employeeId, employeeName, city, state, country, yearsOfExperience);

        this.programmingLanguage = programmingLanguage;

        calculateSalary();
    }

    private void calculateSalary() {

        if (yearsOfExperience >= 5) {
            salaryPackage = baseSalary + 4.0;
        } else if (yearsOfExperience >= 3) {
            salaryPackage = baseSalary + 2.0;
        } else {
            salaryPackage = baseSalary;
        }
    }


    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Final Salary Package: " + salaryPackage + " LPA");
    }
}