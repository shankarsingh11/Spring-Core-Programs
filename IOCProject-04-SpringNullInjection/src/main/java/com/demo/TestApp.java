package com.demo;

import com.demo.comp.PersonInfo;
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
        System.out.println("Bean id is :: " + Arrays.toString(context.getBeanDefinitionNames()));
System.in.read();

        System.out.println();

        PersonInfo personInfo = context.getBean("pinfo",PersonInfo.class);
        System.out.println(personInfo);

        System.out.println("***********Application Container closed..************");

        

    }
}
