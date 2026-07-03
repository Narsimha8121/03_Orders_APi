package com.nt.ecomm.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class OrderDto {

	private Integer orderId;

	private String ordertrackingNum;

	private String razorPayOrderId;// payment initated

	private String email;

	private String orderStatus;

	private double totalPrice;
	
	private int totalQunatity;

	private String razorPayPaymentId;// payment completed

	private String invoiceUrl;

	private LocalDate deliveryDate;

}
