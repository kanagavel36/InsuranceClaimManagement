package com.insuranceclaimmanagement.main.dto;

public class MasterCityDto {
	private Integer cityId;
	private String cityName;
	private Integer stateId;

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

	public Integer getStateId() {
		return stateId;
	}

	public void setStateId(Integer stateId) {
		this.stateId = stateId;
	}

	@Override
	public String toString() {
		return "MasterCityDto{" + "cityId=" + cityId + ", cityName='" + cityName + '\'' + ", stateId=" + stateId + '}';
	}
}