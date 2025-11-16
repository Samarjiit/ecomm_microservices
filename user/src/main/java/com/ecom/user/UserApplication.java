package com.ecom.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class UserApplication {

	public static void main(String[] args) {
		// 🔥 Force JVM timezone BEFORE anything else initializes
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		System.out.println("Default JVM TimeZone = " + TimeZone.getDefault().getID());

		SpringApplication.run(UserApplication.class, args);
	}
}
