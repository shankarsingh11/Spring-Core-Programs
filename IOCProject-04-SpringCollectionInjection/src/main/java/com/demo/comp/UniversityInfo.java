package com.demo.comp;

import java.time.LocalDate;
import java.util.Map;
import java.util.Properties;

public class UniversityInfo {

    private Map<Integer,String> facultyDetails;
    private Map<String, LocalDate> localDate;
    private Properties iplInfo;

    public void setIplInfo(Properties iplInfo) {
        this.iplInfo = iplInfo;
    }

    public void setFacultyDetails(Map<Integer, String> facultyDetails) {
        this.facultyDetails = facultyDetails;
        System.out.println("Implementation class is ::" + facultyDetails.getClass().getName());
    }

    public void setLocalDate(Map<String, LocalDate> localDate) {
        this.localDate = localDate;
    }

    @Override
    public String toString() {
        return "UniversityInfo{" +
                "facultyDetails=" + facultyDetails +
                ", localDate=" + localDate +
                ", iplInfo=" + iplInfo +
                '}';
    }
}
