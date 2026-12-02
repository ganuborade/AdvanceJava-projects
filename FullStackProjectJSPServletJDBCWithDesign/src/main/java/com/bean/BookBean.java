package com.bean;

import java.io.Serializable;

public class BookBean implements Serializable{
	
	private String bcode,bname,author;
	
	private double price;
	private int qty;


	public BookBean() {
		super();
		
	}
	public BookBean(String bcode, String bname, String author, double price, int qty) {
		super();
		this.bcode = bcode;
		this.bname = bname;
		this.author = author;
		this.price = price;
		this.qty = qty;
	}



	public String getBcode() {
		return bcode;
	}


	public void setBcode(String bcode) {
		this.bcode = bcode;
	}


	public String getBname() {
		return bname;
	}


	public void setBname(String bname) {
		this.bname = bname;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public int getQty() {
		return qty;
	}


	public void setQty(int qty) {
		this.qty = qty;
	}



	@Override
	public String toString() {
		return "BookBean [bcode=" + bcode + ", bname=" + bname + ", author=" + author + ", price=" + price + ", qty="
				+ qty + "]";
	}


	

}
