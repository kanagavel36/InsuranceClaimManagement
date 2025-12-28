package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "master_gender")
public class MasterGenderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "gender_id")
    private Integer genderId;

    @NotBlank
    @Size(max = 20)
    @Column(name = "gender_name", nullable = false, unique = true, length = 20)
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
        return "MasterGenderEntity{" +
                "genderId=" + genderId +
                ", genderName='" + genderName + '\'' +
                '}';
    }
}