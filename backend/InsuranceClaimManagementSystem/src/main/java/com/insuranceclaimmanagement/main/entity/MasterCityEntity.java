package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "master_city")
public class MasterCityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id")
    private Integer cityId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "city_name", nullable = false, length = 100)
    private String cityName;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "state_id", nullable = false)
    private MasterStateEntity state;

    // Getters & Setters
    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public MasterStateEntity getState() {
        return state;
    }

    public void setState(MasterStateEntity state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "MasterCityEntity{" +
                "cityId=" + cityId +
                ", cityName='" + cityName + '\'' +
                ", state=" + (state != null ? state.getStateId() : null) +
                '}';
    }
}