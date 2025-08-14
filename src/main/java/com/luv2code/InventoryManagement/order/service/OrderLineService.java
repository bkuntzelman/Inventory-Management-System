package com.luv2code.InventoryManagement.order.service;

import java.util.List;

import com.luv2code.InventoryManagement.order.dto.OrderLineDTO;

public interface OrderLineService {

	public List<OrderLineDTO> getOrderLines();

	public void saveOrderLine(OrderLineDTO theOrderLine);

	List<OrderLineDTO> getOrderLinesbyOrderHeaderID(int orderHeaderID);
	
	public void deleteOrderLine(int theId);
	
	
}
