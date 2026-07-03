package com.nt.ecomm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@SpringBootApplication
public class Application {
	
	@Value("${razorpay.key}")
	private String keyId;
	@Value("${razorpay.secret}")
	private String keySecret;


	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	@Bean
	public RazorpayClient razorpayClient() throws RazorpayException {
	    return new RazorpayClient(keyId, keySecret);
	}

}
