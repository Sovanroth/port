package com.sovanroth.porfolio.feature.workinfo.dto;

public class WorkResponse {

    private String id;
    private String companyName;
    private String createdDate;
    private String startedDate;
    private String endDate;
    private String durationAsMonth;

    public WorkResponse(String id, String companyName, String createdDate, String startedDate, String endDate, String durationAsMonth) {
        this.id = id;
        this.companyName = companyName;
        this.createdDate = createdDate;
        this.startedDate = startedDate;
        this.endDate = endDate;
        this.durationAsMonth = durationAsMonth;
    }

    public String getDurationAsMonth() {
        return durationAsMonth;
    }

    public void setDurationAsMonth(String durationAsMonth) {
        this.durationAsMonth = durationAsMonth;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getStartedDate() {
        return startedDate;
    }

    public void setStartedDate(String startedDate) {
        this.startedDate = startedDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
