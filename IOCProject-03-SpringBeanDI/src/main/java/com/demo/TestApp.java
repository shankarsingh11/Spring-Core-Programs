package com.demo;

import com.demo.comp.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.Arrays;

public class TestApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");
        System.out.println("Bean Id is :: " + Arrays.toString(context.getBeanDefinitionNames()));
         System.in.read();
        Student std1 = context.getBean("com.demo.comp.Student",Student.class);
        System.out.println(std1);


        Student std2 = context.getBean("com.demo.comp.Student",Student.class);
        System.out.println(std2);

        System.out.println("***********Application Container closed..************");

        

    }
}
