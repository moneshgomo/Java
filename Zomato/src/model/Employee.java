package model;

import enums.City;
import enums.State;
import enums.Country;

public class Employee {

    protected int employeeId;
    protected String employeeName;
    protected City city;
    protected State state;
    protected Country country;
    protected double baseSalary;
    protected int yearsOfExperience;

    public Employee(int employeeId, String employeeName,
                    City city, State state, Country country,
                    int yearsOfExperience) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.city = city;
        this.state = state;
        this.country = country;
        this.yearsOfExperience = yearsOfExperience;

        this.baseSalary = 6.0;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Country: " + country);
        System.out.println("Experience: " + yearsOfExperience + " years");
    }
}