package org.example.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");

        Employee emp = (Employee) context.getBean("employee");
        emp.display();

        Employee emp2 = (Employee) context.getBean("employeeConstructor");
        System.out.println("\nConstructor DI:");
        System.out.println("Id: " + emp2.getId());
        System.out.println("Name: " + emp2.getName());

        ((ClassPathXmlApplicationContext) context).close();




    }
}
