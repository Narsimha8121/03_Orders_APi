package com.nt.ecomm.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.ecomm.dto.AddressDto;
import com.nt.ecomm.dto.CustomerDto;
import com.nt.ecomm.dto.OrderDto;
import com.nt.ecomm.dto.OrderItemDto;
import com.nt.ecomm.dto.PaymentCallBackDto;
import com.nt.ecomm.entities.Address;
import com.nt.ecomm.entities.Customer;
import com.nt.ecomm.entities.Order;
import com.nt.ecomm.entities.OrderItem;
import com.nt.ecomm.modelMapper.AddressMapper;
import com.nt.ecomm.repo.AddressRepo;
import com.nt.ecomm.repo.CustomerRepo;
import com.nt.ecomm.repo.OrderItemRepo;
import com.nt.ecomm.repo.OrderRepo;
import com.nt.ecomm.request.PurchaseOrderRequest;
import com.nt.ecomm.response.PurchaseOrderResponse;
@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepo orderRepo;

	@Autowired
	private CustomerRepo customerRepo;

	@Autowired
	private AddressRepo addressRepo;

	@Autowired
	private OrderItemRepo orderItemRepo;

	@Autowired
	RazorpayService razorpayService;
	
	@Autowired
	EmailService emailService;

	@Override
	public PurchaseOrderResponse createOrder(PurchaseOrderRequest request) {
     System.out.println("Service");
		CustomerDto customerDto = request.getCustomer();
		AddressDto addressDto = request.getAddress();
		OrderDto orderDto = request.getOrder();
		List<OrderItemDto> orderItemsDto = request.getOrderItems();
		// check customer present in db and save f required
		Customer c = customerRepo.findByEmail(customerDto.getEmail());
		if (c == null) {
			// interservice communication

			c = new Customer();
			c.setEmail(customerDto.getEmail());
			c.setName(customerDto.getName());
			c.setPhoneNo(customerDto.getPhoneNo());
			customerRepo.save(c);
		}
		// save address
		Address address = AddressMapper.convertToEntity(addressDto);
		address.setCustomer(c);
		addressRepo.save(address);

		// SaveOrder
		Order neworder = new Order();
		String orderTrackingNum = generateOrderTrackingNum();
		neworder.setOrdertrackingNum(generateOrderTrackingNum());
		com.razorpay.Order paymentOrder = razorpayService.createPaymentOrder(orderDto.getTotalPrice());
		neworder.setEmail(c.getEmail());
		neworder.setRazorPayOrderId(paymentOrder.get("id"));
		neworder.setOrderStatus(paymentOrder.get("status"));
		neworder.setTotalPrice(orderDto.getTotalPrice());
		neworder.setTotalQunatity(orderDto.getTotalQunatity());
		neworder.setCustomer(c);
		neworder.setAddress(address);

		orderRepo.save(neworder);
		// save orderItems

		for (OrderItemDto itemDto : orderItemsDto) {
			OrderItem item = new OrderItem();
			BeanUtils.copyProperties(itemDto, item,"id");
			item.setOrder(neworder);
			System.out.println("item order id"+item.getOrder());
			System.out.println("");
			orderItemRepo.save(item);
		}

		// prepare and return response
		PurchaseOrderResponse resp = PurchaseOrderResponse.builder().razorpayOrderId(paymentOrder.get("id"))
				.orderStatus(paymentOrder.get("status")).orderTrackingNumber(orderTrackingNum).build();
		return resp;
	}

	@Override
	public PurchaseOrderResponse updateOrder(PaymentCallBackDto paymentCallDto) {
		// TODO Auto-generated method stub
      System.out.println("paymentCallDto--"+paymentCallDto.getRzorPayOrderId());
		Order order = orderRepo.findByRazorPayOrderId(paymentCallDto.getRzorPayOrderId());
		if (order != null) {
			order.setOrderStatus("CONFIRMED");
			order.setDeliveryDate(LocalDate.now().plusDays(3));
			order.setRazorPayPaymentId(paymentCallDto.getRazorPaymentId());
			orderRepo.save(order);
			
			String subject="Your order Confirmed";
			String body="Thank you willl recive your order on "+order.getDeliveryDate();
			//emailService.sendEmail(order.getEmail(), subject, body);
		}
		// prepare and return response
		PurchaseOrderResponse resp = PurchaseOrderResponse.builder().razorpayOrderId(paymentCallDto.getRzorPayOrderId())
				.orderStatus(order.getOrderStatus()).orderTrackingNumber(order.getOrderStatus()).build();
		System.out.println("resp"+resp);
		return resp;
	}

	@Override
	public List<OrderDto> getOrdersByEmail(String email) {
		// TODO Auto-generated method stub
		List<Order> orderList = orderRepo.findByEmail(email);
		List<OrderDto> orderListDto = new ArrayList<>();
		for (Order order : orderList) {
			OrderDto dto = new OrderDto();
			BeanUtils.copyProperties(order, dto);
			orderListDto.add(dto);
		}
		return orderListDto;
	}

	private String generateOrderTrackingNum() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		String timestamp = sdf.format(new Date());
		String randomeUuid = UUID.randomUUID().toString().substring(0, 5).toUpperCase();

		return "OD" + timestamp + randomeUuid;

	}

}
