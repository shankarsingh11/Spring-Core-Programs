package com.demo.comp;

import java.util.List;
import  java.time.LocalDate;

public class College {

    private List<String> studentName;
    private List<LocalDate> localDate;

    public void setStudentName(List<String> studentName) {
        this.studentName = studentName;
        System.out.println("Implementation list is :: " +  studentName.getClass().getName());
    }

    public void setLocalDate(List<LocalDate> localDate) {
        this.localDate = localDate;
    }

    @Override
    public String toString() {
        return "College{" +
                "studentName=" + studentName +
                ", dateList=" + localDate +
                '}';
    }
}
