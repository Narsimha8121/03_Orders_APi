package com.nt.ecomm.request;

import java.util.List;

import com.nt.ecomm.dto.AddressDto;
import com.nt.ecomm.dto.CustomerDto;
import com.nt.ecomm.dto.OrderDto;
import com.nt.ecomm.dto.OrderItemDto;

import lombok.Data;

@Data
public class PurchaseOrderRequest {

	private CustomerDto customer;
	
	private AddressDto address;
	
	private OrderDto order;
	
	private List<OrderItemDto> orderItems;
}
