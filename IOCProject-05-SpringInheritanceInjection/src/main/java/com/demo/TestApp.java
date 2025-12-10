package com.demo;

import com.demo.comp.Car;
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

        Car car1 = context.getBean("car1",Car.class);
        System.out.println(car1+"\t"+car1.hashCode());
        System.out.println();

        Car car2 = context.getBean("car2",Car.class);
        System.out.println(car2+"\t"+car2.hashCode());
        System.out.println();

        Car car3 = context.getBean("car3",Car.class);
        System.out.println(car3+"\t"+car3.hashCode());

//
//        Car baseCar = context.getBean("baseCar",Car.class);
//        System.out.println(baseCar+"\t"+baseCar.hashCode());



        System.out.println();

        

    }
}
