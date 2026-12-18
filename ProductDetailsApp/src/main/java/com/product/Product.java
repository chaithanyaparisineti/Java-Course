package com.product;

public class Product {
	private int productId;
	private String productName;
	private double price;
	private int quantity;
	
	public Product(int productId,String productName,double price,int quantity) {
		this.productId=productId;
		this.productName=productName;
		this.price=price;
		this.quantity=quantity;
	}
	public void display() {
		System.out.println("----product Detaills----");
		System.out.println("Product Id:"+productId);
		System.out.println("Product Name:"+productName);
		System.out.println("Price:"+price);
		System.out.println("Quantity:"+quantity);
	}
}
