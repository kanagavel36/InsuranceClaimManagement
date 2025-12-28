package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "master_state")
public class MasterStateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "state_id")
    private Integer stateId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "state_name", nullable = false, length = 100)
    private String stateName;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false)
    private MasterCountryEntity country;

    @OneToMany(mappedBy = "state", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MasterCityEntity> cities;

    // Getters & Setters
    public Integer getStateId() {
        return stateId;
    }

    public void setStateId(Integer stateId) {
        this.stateId = stateId;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public MasterCountryEntity getCountry() {
        return country;
    }

    public void setCountry(MasterCountryEntity country) {
        this.country = country;
    }

    public List<MasterCityEntity> getCities() {
        return cities;
    }

    public void setCities(List<MasterCityEntity> cities) {
        this.cities = cities;
    }

    @Override
    public String toString() {
        return "MasterStateEntity{" +
                "stateId=" + stateId +
                ", stateName='" + stateName + '\'' +
                ", country=" + (country != null ? country.getCountryId() : null) +
                '}';
    }
}