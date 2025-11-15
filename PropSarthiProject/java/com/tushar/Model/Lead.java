package com.tushar.Model;

import javax.persistence.*;

import com.tushar.enumClasses.IsActive;
import com.tushar.enumClasses.LeadStatus;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Lead implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Type and classification
    private String leadType;      // Hot, Warm, Cold
    private String dealType;      // Buy, Sell, Rent
    private LeadStatus status;        // New, Contacted, Converted, Closed, etc.

    // Future-use flags
    private IsActive isActive;
    private String flag2;

    private LocalDateTime createdAt;
    private String assingBy;
    private LocalDateTime updatedAt;

    // Source Inquiry
    @OneToOne
    @JoinColumn(name = "inquiry_id")
    private Inquiry inquiry;

    // Assigned agent
    @ManyToOne
    @JoinColumn(name = "agent_id")
    private agentUser assignedAgent;
    
    @OneToMany(mappedBy = "lead", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AddNotes> notes = new ArrayList<>();

    public List<AddNotes> getNotes() {
        return notes;
    }

    public void setNotes(List<AddNotes> notes) {
        this.notes = notes;
    }


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLeadType() {
		return leadType;
	}

	public void setLeadType(String leadType) {
		this.leadType = leadType;
	}

	public String getDealType() {
		return dealType;
	}

	public void setDealType(String dealType) {
		this.dealType = dealType;
	}

	public LeadStatus getStatus() {
		return status;
	}

	public void setStatus(LeadStatus status) {
		this.status = status;
	}

	public IsActive getIsActive() {
		return isActive;
	}

	public void setIsActive(IsActive isActive) {
		this.isActive = isActive;
	}

	public String getFlag2() {
		return flag2;
	}

	public void setFlag2(String flag2) {
		this.flag2 = flag2;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Inquiry getInquiry() {
		return inquiry;
	}

	public void setInquiry(Inquiry inquiry) {
		this.inquiry = inquiry;
	}

	public agentUser getAssignedAgent() {
		return assignedAgent;
	}

	public void setAssignedAgent(agentUser assignedAgent) {
		this.assignedAgent = assignedAgent;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getAssingBy() {
		return assingBy;
	}

	public void setAssingBy(String assingBy) {
		this.assingBy = assingBy;
	}

	
   
}
