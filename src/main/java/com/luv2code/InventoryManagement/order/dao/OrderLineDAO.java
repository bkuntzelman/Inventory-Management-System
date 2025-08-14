package com.luv2code.InventoryManagement.order.dao;

import java.util.List;

import org.hibernate.Session;

import com.luv2code.InventoryManagement.order.entity.OrderLine;

public interface OrderLineDAO {
	
	public List<OrderLine> getOrderLines();
	
	public void saveOrderLine(OrderLine theOrderLine);
	
	public List<OrderLine> getOrderLineByOrderHeaderID(int orderHeaderId);

	public void deleteOrderLine(int theId);
}
