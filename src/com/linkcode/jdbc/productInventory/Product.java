package com.linkcode.jdbc.productInventory;

public class Product {
	
	private int pid;
	private String pname;
	private double price;
	private int qn;
	
	
	public Product(int pid, String pname, double price, int qn) {
		super();
		this.pid = pid;
		this.pname = pname;
		
		this.price = price;
		this.qn = qn;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQn() {
		return qn;
	}
	public void setQn(int qn) {
		this.qn = qn;
	}
}
