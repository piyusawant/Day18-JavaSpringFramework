package com.example.spring;

// POJO class(Employee)
public class Employee
{
    private int id;
    private String name;
    private Department department;

    //Default constructor (required for setter injection)
    public Employee()
    {
        System.out.println("Default Employee Constructor Called");
    }

    //Constructor Injection
    public Employee(int id, String name, Department department)
    {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    //Setter injection
    public void setId(int id)
    {
        this.id = id;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setDepartment(Department department)
    {
        this.department = department;
    }

    //Lifecycle Method

    public void init()
    {
        System.out.println("Employee Bean Initialized");
    }
    public void destroy()
    {
        System.out.println("Employee Bean Destroyed");
    }
    public void display()
    {
        System.out.println("Employee ID : " + id);
        System.out.println("Employee Name : " + name);
        System.out.println("Employee ID : " + department.getDeptName());
    }
}
