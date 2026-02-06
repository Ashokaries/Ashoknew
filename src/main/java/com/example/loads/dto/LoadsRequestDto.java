package com.example.loads.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LoadsRequestDto {

    private long accountId;
    private String billingNo;
    private boolean isHazmat;
    private String containerNo;

    public String getBillingNo() {
        return billingNo;
    }

    public void setBillingNo(String billingNo) {
        this.billingNo = billingNo;
    }

    public boolean isHazmat() {
        return isHazmat;
    }

    public void setHazmat(boolean hazmat) {
        isHazmat = hazmat;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public LocalDateTime getScheduleStartTime() {
        return scheduleStartTime;
    }

    public void setScheduleStartTime(LocalDateTime scheduleStartTime) {
        this.scheduleStartTime = scheduleStartTime;
    }

    public LocalDateTime getScheduleEndTime() {
        return scheduleEndTime;
    }

    public void setScheduleEndTime(LocalDateTime scheduleEndTime) {
        this.scheduleEndTime = scheduleEndTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private String chassisNo;
    private LocalDateTime scheduleStartTime;
    private LocalDateTime scheduleEndTime;

    public LocationDto getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(LocationDto pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public LocationDto getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(LocationDto dropLocation) {
        this.dropLocation = dropLocation;
    }

    private LocationDto pickupLocation;
    private LocationDto dropLocation;
    private String status;

}

