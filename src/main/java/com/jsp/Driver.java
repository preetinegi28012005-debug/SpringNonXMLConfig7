package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Employee;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Employee employee = context.getBean(Employee.class);

        System.out.println(employee);
        System.out.println(employee.getEmployeeId());
        System.out.println(employee.getEmployeeName());

        context.close();
        System.out.println("Container Closed");
    }
}
