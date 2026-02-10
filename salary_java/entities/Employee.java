package com.henderson.salary_java.entities;

public class Employee {
    private String name;
    private double grossSalary;

    public Employee(String name, double grossSalary){
        this.name = name;
        this.grossSalary = grossSalary;
    }
    public Employee(){};

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getGrossSalary(){
        return this.grossSalary;
    }
    public void setGrossSalary(double grossSalary){
        this.grossSalary = grossSalary;
    }
}
