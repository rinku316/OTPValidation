package com.example.demo.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.UserEntity.UserOtp;

public interface userOTPRepository extends JpaRepository<UserOtp, Integer> {
	UserOtp findByotp(String otp);
}
