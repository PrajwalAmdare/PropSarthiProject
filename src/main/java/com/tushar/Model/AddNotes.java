package com.tushar.Model;

import java.sql.*;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.tushar.enumClasses.IsActive;
@Entity
public class AddNotes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String visitType;
    private String title;
    private String remark;
    private Date date;
    private Time time;

    private IsActive status;

    @ManyToOne
    @JoinColumn(name = "lead_id")
    private Lead lead;

    // Getters and Setters
    private String imagePath; // Stores relative/absolute path or URL

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }


    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getVisitType() { return visitType; }
    public void setVisitType(String visitType) { this.visitType = visitType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public Time getTime() { return time; }
    public void setTime(Time time) { this.time = time; }

    public IsActive getStatus() { return status; }
    public void setStatus(IsActive status) { this.status = status; }

    public Lead getLead() { return lead; }
    public void setLead(Lead lead) { this.lead = lead; }
}
