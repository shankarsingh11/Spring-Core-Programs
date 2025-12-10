package com.demo.comp;

//Target Class (User-defined)
public class Student {

 private  Integer sno;
 private String sname;
 private  String saddrs;
 private Float avg;


 static {
     System.out.println("Student.class file is loaded....");
 }

    public Student(Integer sno, String sname, String saddrs, Float avg) {
        this.sno = sno;
        this.sname = sname;
        this.saddrs = saddrs;
        this.avg = avg;
        System.out.println("Student :: 4 Param Constructor");
    }


    @Override
    public String toString() {
        return "Student{" +
                "sno=" + sno +
                ", sname='" + sname + '\'' +
                ", saddrs='" + saddrs + '\'' +
                ", age=" + avg +
                '}';
    }


}
