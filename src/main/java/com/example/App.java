package com.example;
import com.example.spring.Employee;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        System.out.println("\n******* Setter Injection *******");
        Employee emp1 = context.getBean("employeeSetter", Employee.class);
        emp1.display();

        System.out.println("\n******* Constructor Injection *******");
        Employee emp2 = context.getBean("employee", Employee.class);
        emp2.display();

        System.out.println();
         context.close();
    }
}

// scope prototype adding then destroy method deos not call second option is scope set singletone
