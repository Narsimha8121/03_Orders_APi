package com.nt.ecomm.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.SneakyThrows;
@Service 
public class RazorpayServiceImpl implements RazorpayService {
	
	@Autowired
	RazorpayClient razorPayclient;
	@Value("${razorpay.key}")
	private String keyId;
	@Value("${razorpay.secret}")
	private String keySecret;

	@Override
	@SneakyThrows
	public Order createPaymentOrder(double amount) {
		this.razorPayclient=new RazorpayClient(keyId,keySecret);
		// TODO Auto-generated method stub
		JSONObject orderRequest=new JSONObject();
		orderRequest.put("amount", amount*100);
		orderRequest.put("currency","INR");
		orderRequest.put("payment_capture", 1);
		
		Order raazoPayOrder = razorPayclient.orders.create(orderRequest);
		return raazoPayOrder;
	}
	
	



}
