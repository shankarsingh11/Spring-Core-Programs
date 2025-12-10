package com.demo;

import com.demo.comp.A;
import com.demo.comp.B;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

public class TestApp {
    public static void main(String[] args) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");

        System.out.println("Bean of no :: " + context.getBeanDefinitionCount());

        System.out.print("Bean names :: ");
        for (String name : context.getBeanDefinitionNames()) {
            System.out.print(" , " + name);
        }

        A aObj = context.getBean("a1", A.class);
        B bObj = context.getBean("b1",B.class);



    }
}
