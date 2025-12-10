package com.demo;

import com.demo.comp.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

public class TestApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");

        System.out.println("Bean of no :: " + context.getBeanDefinitionCount());

        System.out.print("Bean names :: ");
        for (String name : context.getBeanDefinitionNames()) {
            System.out.print(" , " + name);
        }

        Student std1 = context.getBean("std1", Student.class);
        System.out.println("\n"+std1);

        System.out.println();

        Student std2 = context.getBean("std2", Student.class);
        System.out.println("\n"+std2);

        System.out.println();

        Student std3 = context.getBean("std3", Student.class);
        System.out.println("\n"+std3);

        System.out.println();

        Student std4 = context.getBean("std4", Student.class);
        System.out.println("\n"+std4);

        System.out.println();


        System.out.println("***********Application Container closed..************");



    }
}
