package com.demo.main;

import com.demo.comp.EnggCourse;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientApp {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        EnggCourse course = context.getBean("cs",EnggCourse.class);
        System.out.println(course);
    }
}
