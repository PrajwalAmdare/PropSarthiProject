package com.tushar.DTOs;

import com.tushar.Model.Inquiry;
import com.tushar.Model.agentUser;
import com.tushar.enumClasses.IsActive;
import com.tushar.enumClasses.LeadStatus;

import java.time.LocalDateTime;

public class LeadDTO {

    private Long id;
    private String leadType;
    private String dealType;
    private LeadStatus status;
    private IsActive isActive;
    private String flag2;
    private String assingBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Long inquiryId;
    private String inquiryCategory;
    private String assignedAgentId;
    private String assignedAgentName;

    // ==================== Static Mapper ====================

    public static LeadDTO fromEntity(com.tushar.Model.Lead lead) {
        LeadDTO dto = new LeadDTO();

        dto.setId(lead.getId());
        dto.setLeadType(lead.getLeadType());
        dto.setDealType(lead.getDealType());
        dto.setStatus(lead.getStatus());
        dto.setIsActive(lead.getIsActive());
        dto.setFlag2(lead.getFlag2());
        dto.setAssingBy(lead.getAssingBy());
        dto.setCreatedAt(lead.getCreatedAt());
        dto.setUpdatedAt(lead.getUpdatedAt());

        Inquiry inquiry = lead.getInquiry();
        if (inquiry != null) {
            dto.setInquiryId(inquiry.getId());
            dto.setInquiryCategory(inquiry.getCategory());
        }

        agentUser agent = lead.getAssignedAgent();
        if (agent != null) {
            dto.setAssignedAgentId(agent.getCpId());
            dto.setAssignedAgentName(agent.getName());
        }

        return dto;
    }

    // ==================== Getters and Setters ====================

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

    public String getAssingBy() {
        return assingBy;
    }

    public void setAssingBy(String assingBy) {
        this.assingBy = assingBy;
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

    public Long getInquiryId() {
        return inquiryId;
    }

    public void setInquiryId(Long inquiryId) {
        this.inquiryId = inquiryId;
    }

    public String getInquiryCategory() {
        return inquiryCategory;
    }

    public void setInquiryCategory(String inquiryCategory) {
        this.inquiryCategory = inquiryCategory;
    }

    public String getAssignedAgentId() {
        return assignedAgentId;
    }

    public void setAssignedAgentId(String assignedAgentId) {
        this.assignedAgentId = assignedAgentId;
    }

    public String getAssignedAgentName() {
        return assignedAgentName;
    }

    public void setAssignedAgentName(String assignedAgentName) {
        this.assignedAgentName = assignedAgentName;
    }
}
