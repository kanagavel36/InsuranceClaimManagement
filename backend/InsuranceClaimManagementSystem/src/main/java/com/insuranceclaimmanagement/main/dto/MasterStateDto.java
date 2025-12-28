package com.insuranceclaimmanagement.main.dto;

public class MasterStateDto {
    private Integer stateId;
    private String stateName;
    private Integer countryId;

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

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    @Override
    public String toString() {
        return "MasterStateDto{" +
                "stateId=" + stateId +
                ", stateName='" + stateName + '\'' +
                ", countryId=" + countryId +
                '}';
    }
}