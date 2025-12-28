package com.insuranceclaimmanagement.main.dto;

public class MasterGenderDto {
    private Integer genderId;
    private String genderName;

    // Getters & Setters
    public Integer getGenderId() {
        return genderId;
    }

    public void setGenderId(Integer genderId) {
        this.genderId = genderId;
    }

    public String getGenderName() {
        return genderName;
    }

    public void setGenderName(String genderName) {
        this.genderName = genderName;
    }

    @Override
    public String toString() {
        return "MasterGenderDto{" +
                "genderId=" + genderId +
                ", genderName='" + genderName + '\'' +
                '}';
    }
}