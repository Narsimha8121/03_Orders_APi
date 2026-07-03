package com.nt.ecomm.service;

import java.util.List;

import com.nt.ecomm.dto.OrderDto;
import com.nt.ecomm.dto.PaymentCallBackDto;
import com.nt.ecomm.request.PurchaseOrderRequest;
import com.nt.ecomm.response.PurchaseOrderResponse;

public interface OrderService {

	
	
	public PurchaseOrderResponse createOrder(PurchaseOrderRequest request);
	
	
	public List<OrderDto> getOrdersByEmail(String email);
	
	
	public PurchaseOrderResponse updateOrder(PaymentCallBackDto paymentCallDto);
}
