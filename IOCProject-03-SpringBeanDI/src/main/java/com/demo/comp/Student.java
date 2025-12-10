package com.demo.comp;

public class Student {

    private  Integer sno;
    private String sname;
    private  Integer sage;
    private String saddress;

    static {
        System.out.println("Student.class file is loaded...");
    }

    public  Student()
    {
        System.out.println("Student :: Zero Param Constructor");
    }

    public void setSno(Integer sno) {
        this.sno = sno;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public void setSaddress(String saddress) {
        this.saddress = saddress;
    }

    public void setSage(Integer sage) {
        this.sage = sage;
    }

    @Override
    public String toString() {
        return "Student{" +
                "sno=" + sno +
                ", sname='" + sname + '\'' +
                ", sage=" + sage +
                ", saddress='" + saddress + '\'' +
                '}';
    }
}
