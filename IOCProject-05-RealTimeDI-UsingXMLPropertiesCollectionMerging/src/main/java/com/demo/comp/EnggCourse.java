package com.demo.comp;

import java.util.Set;

public class EnggCourse {

    private Set<String> courses;

    static {
        System.out.println("EnggCourse.class file is loaded..");
    }

    public EnggCourse()
    {
        System.out.println("EnggCourse:: Zero param constructor used...");
    }

    public void setCourses(Set<String> courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return "EnggCourse{" +
                "courses=" + courses +
                '}';
    }
}
