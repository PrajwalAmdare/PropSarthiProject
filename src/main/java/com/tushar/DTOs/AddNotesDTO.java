package com.tushar.DTOs;


import java.sql.Date;
import java.sql.Time;

import com.tushar.enumClasses.IsActive;

public class AddNotesDTO {
    private String visitType;
    private String title;
    private String remark;
    private Date date;
    private Time time;
    private IsActive status;
    private Long leadId;
    private String imagePath;
    
    
    
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public String getVisitType() {
		return visitType;
	}
	public void setVisitType(String visitType) {
		this.visitType = visitType;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public Time getTime() {
		return time;
	}
	public void setTime(Time time) {
		this.time = time;
	}
	
	public Long getLeadId() {
		return leadId;
	}
	public void setLeadId(Long leadId) {
		this.leadId = leadId;
	}
	public IsActive getStatus() {
		return status;
	}
	public void setStatus(IsActive status) {
		this.status = status;
	}

    // Getters and Setters
    
    
    
}

