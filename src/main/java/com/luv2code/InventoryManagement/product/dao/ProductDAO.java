package com.luv2code.InventoryManagement.product.dao;

import java.util.List;

import com.luv2code.InventoryManagement.product.entity.Product;

public interface ProductDAO {
	
	 List<Product> getProducts();

	public void saveProduct(Product theProduct);

	public Product getProduct(int theId);

	public void deleteProduct(int theId);
	
	public Product getProduct(String name);

}
