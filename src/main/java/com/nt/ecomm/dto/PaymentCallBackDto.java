package com.nt.ecomm.dto;

import lombok.Data;

@Data
public class PaymentCallBackDto {

	
	private String rzorPayOrderId;
	private String razorPaymentId;
	private String razorPaySignature;
}
