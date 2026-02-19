package com.example.demo.UserEntity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class UserOtp {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int otiId;
	@Column
	String otp;
	@Column
	int userId;
	@Column
	LocalDateTime createdTime;
	
	public UserOtp() {
		super();
		// TODO Auto-generated constructor stub
	}



	public UserOtp(int otiId, String otp, int userId, LocalDateTime createdTime) {
		super();
		this.otiId = otiId;
		this.otp = otp;
		this.userId = userId;
		this.createdTime = createdTime;
	}



	public int getOtiId() {
		return otiId;
	}

	public void setOtiId(int otiId) {
		this.otiId = otiId;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public LocalDateTime getCreatedTime() {
		return createdTime;
	}

	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}
	
	
	
	
	
}
