package Day5;

import java.io.Serializable;

public class Employee implements Serializable
{
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department,
             double salary)
    {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display()
    {
        System.out.println(
                id + " | " +
                name + " | " +
                department + " | " +
                salary);
    }
}