package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "master_country")
public class MasterCountryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id")
    private Integer countryId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "country_name", nullable = false, unique = true, length = 100)
    private String countryName;

    @OneToMany(mappedBy = "country", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MasterStateEntity> states;

    // Getters & Setters
    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public List<MasterStateEntity> getStates() {
        return states;
    }

    public void setStates(List<MasterStateEntity> states) {
        this.states = states;
    }

    @Override
    public String toString() {
        return "MasterCountryEntity{" +
                "countryId=" + countryId +
                ", countryName='" + countryName + '\'' +
                '}';
    }
}