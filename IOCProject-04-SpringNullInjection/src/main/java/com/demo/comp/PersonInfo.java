package com.demo.comp;

import java.time.LocalDate;
import java.util.Date;

public class PersonInfo {

    private Integer pno;
    private String pname;
    private String paddress;
    private LocalDate dob;
    private LocalDate dom;
    private LocalDate doj;

    public PersonInfo(Integer pno, String pname, String paddress, LocalDate dob, LocalDate dom, LocalDate doj) {
        this.pno = pno;
        this.pname = pname;
        this.paddress = paddress;
        this.dob = dob;
        this.dom = dom;
        this.doj = doj;
    }

    @Override
    public String toString() {
        return "PersonInfo{" +
                "pno=" + pno +
                ", pname='" + pname + '\'' +
                ", paddress='" + paddress + '\'' +
                ", dob=" + dob +
                ", dom=" + dom +
                ", doj=" + doj +
                '}';
    }
}
