package com.example.demo.UserService;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.UserEntity.User;
import com.example.demo.UserEntity.UserOtp;
import com.example.demo.UserRepository.UserRepository;
import com.example.demo.UserRepository.userOTPRepository;

@Service
public class UserService {
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	userOTPRepository userOtprepo;
		

	@Autowired
	JavaMailSender javaMailSender;
	
	
	public void register(User user) {
		userRepo.save(user);
	}
	
	
	public boolean loginAndGenerateOTP(String emailId, String password) {
		User user = userRepo.findByEmail(emailId);
		
		if(user == null) {
			return false;
		} 
		
		if(!user.getPassword().equals(password)) {
			return false;
		}
		
		
		int otpNum = new Random().nextInt(100000, 1000000);
		String otp = String.valueOf(otpNum);
		
		UserOtp  userOtp = new UserOtp();
		userOtp.setOtp(otp);
		userOtp.setUserId(user.getId());
		userOtp.setCreatedTime(LocalDateTime.now());
		userOtprepo.save(userOtp);
		
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(user.getEmail());
		message.setSubject("Your Secure OTP Code — Valid for Limited Time");
		message.setText( "Dear" +user.getName()+","+
	            "\n Your One-Time Password (OTP) is: " + otp + "\n\n" +
	            "This OTP is valid for 10 minutes.\n" +
	            "Do not share this code with anyone.\n\n" +
	            "Thank you,\nSecurity Team");
		
		javaMailSender.send(message);
		
		return true;
		
	}
	
	public boolean varifyOtp(String otp) {
		UserOtp userOtp = userOtprepo.findByotp(otp);
		
		if(userOtp == null) {
			return false;
		}
		
		System.out.println(userOtp.getOtp());
		
		LocalDateTime expiryTime = userOtp.getCreatedTime().plusMinutes(2);
		
		if(LocalDateTime.now().isAfter(expiryTime)) {
			return false;  
		}
		
		return true;
	}

} 
