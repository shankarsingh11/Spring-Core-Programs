package com.demo;

import com.demo.comp.WishMessageGenerator;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

public class ConstructionSetterInjectionApp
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

        WishMessageGenerator wishMessage = context.getBean("wmg",WishMessageGenerator.class);
        System.out.println("\n"+wishMessage);

        System.out.println("***********Application Container closed..************");



    }
}
