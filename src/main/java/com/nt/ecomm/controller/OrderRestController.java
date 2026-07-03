package com.nt.ecomm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.ecomm.dto.OrderDto;
import com.nt.ecomm.dto.PaymentCallBackDto;
import com.nt.ecomm.request.PurchaseOrderRequest;
import com.nt.ecomm.response.ApiResponse;
import com.nt.ecomm.response.PurchaseOrderResponse;
import com.nt.ecomm.service.OrderService;

@RestController
@CrossOrigin
public class OrderRestController {

	@Autowired
	private OrderService orderService;

	@PostMapping("/order")
	public ResponseEntity<ApiResponse<PurchaseOrderResponse>> createOrder(@RequestBody PurchaseOrderRequest request) {
		ApiResponse<PurchaseOrderResponse> resp = new ApiResponse<>();
            System.out.println("createOrder"+request);
		PurchaseOrderResponse orderResp = orderService.createOrder(request);

		if (orderResp != null) {
			resp.setStatus(200);
			resp.setMessage("Order Created");
			resp.setData(orderResp);
			return new ResponseEntity<>(resp, HttpStatus.OK);
		} else {
			resp.setStatus(500);
			resp.setMessage("Order Creation Failed");
			resp.setData(null);
			return new ResponseEntity<>(resp, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/order")
	public ResponseEntity<ApiResponse<PurchaseOrderResponse>> createOrder(@RequestBody PaymentCallBackDto request) {
		ApiResponse<PurchaseOrderResponse> resp = new ApiResponse<>();
        System.out.println("request---"+request);
		PurchaseOrderResponse orderResp = orderService.updateOrder(request);
		

		if (orderResp != null) {
			resp.setStatus(200);
			resp.setMessage("Order Confimed");
			resp.setData(orderResp);
			return new ResponseEntity<>(resp, HttpStatus.OK);
		} else {
			resp.setStatus(500);
			resp.setMessage("Order Creation Failed");
			resp.setData(null);
			return new ResponseEntity<>(resp, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/orders/{email}")
	public ResponseEntity<ApiResponse<List<OrderDto>>> getOrders(@PathVariable String email) {
		ApiResponse<List<OrderDto>> resp = new ApiResponse<>();

		List<OrderDto> orderByEmail = orderService.getOrdersByEmail(email);

		if (!orderByEmail.isEmpty()) {
			resp.setStatus(200);
			resp.setMessage("Order Confimed");
			resp.setData(orderByEmail);
			return new ResponseEntity<>(resp, HttpStatus.OK);
		} else {
			resp.setStatus(500);
			resp.setMessage("Failed to fetch orders");
			resp.setData(null);
			return new ResponseEntity<>(resp, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
