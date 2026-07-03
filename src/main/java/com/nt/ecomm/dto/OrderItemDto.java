package com.nt.ecomm.dto;

import lombok.Data;

@Data
public class OrderItemDto {

	private Long Id;

	private int quantity;

	private String imageUrl;
	private double unitPrice;

	private String productName;
	
	

}
