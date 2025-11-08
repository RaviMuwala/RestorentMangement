package com.model;

public class Booking {
	private int id;
	private String name;
	private String pincode;
	private String mob;
	private String address;
	
	
	public Booking() {
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public Booking(int id, String name, String pincode, String mob, String address) {
		super();
		this.id = id;
		this.name = name;
		this.pincode = pincode;
		this.mob = mob;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Booking [id=" + id + ", name=" + name + ", pincode=" + pincode + ", mob=" + mob + ", address=" + address
				+ "]";
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	

}
