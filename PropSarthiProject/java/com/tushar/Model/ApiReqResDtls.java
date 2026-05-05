package com.tushar.Model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.tushar.enumClasses.IsActive;

@Entity
public class ApiReqResDtls {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String cid;
	private String server;
	private String apiUrl;
	private String method;
	private String token;
	private String req;
	private String res;
	
	@Enumerated(EnumType.STRING)
	private IsActive isActive = IsActive.Y;//Y,N
	private Date createAt;
	private Date updateAt;
	private String createdBy;
	private String updatedBy;
	
	public ApiReqResDtls() {
		super();
	}


	public ApiReqResDtls(long id, String cid, String server, String apiUrl, String method, String token, String req,
			String res, IsActive isActive, Date createAt, Date updateAt, String createdBy, String updatedBy) {
		super();
		this.id = id;
		this.cid = cid;
		this.server = server;
		this.apiUrl = apiUrl;
		this.method = method;
		this.token = token;
		this.req = req;
		this.res = res;
		this.isActive = isActive;
		this.createAt = createAt;
		this.updateAt = updateAt;
		this.createdBy = createdBy;
		this.updatedBy = updatedBy;
	}


	@Override
	public String toString() {
		return "ApiReqResDtls [id=" + id + ", cid=" + cid + ", server=" + server + ", apiUrl=" + apiUrl + ", method="
				+ method + ", token=" + token + ", req=" + req + ", res=" + res + ", isActive=" + isActive
				+ ", createAt=" + createAt + ", updateAt=" + updateAt + ", createdBy=" + createdBy + ", updatedBy="
				+ updatedBy + "]";
	}


	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getServer() {
		return server;
	}

	public void setServer(String server) {
		this.server = server;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getReq() {
		return req;
	}

	public void setReq(String req) {
		this.req = req;
	}

	public String getRes() {
		return res;
	}

	public void setRes(String res) {
		this.res = res;
	}

	public IsActive getIsActive() {
		return isActive;
	}

	public void setIsActive(IsActive isActive) {
		this.isActive = isActive;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

	public Date getUpdateAt() {
		return updateAt;
	}

	public void setUpdateAt(Date updateAt) {
		this.updateAt = updateAt;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}



	public String getApiUrl() {
		return apiUrl;
	}



	public void setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
	}


	public String getMethod() {
		return method;
	}


	public void setMethod(String method) {
		this.method = method;
	}
	
	
}
