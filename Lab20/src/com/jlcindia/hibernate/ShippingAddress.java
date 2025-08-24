package com.jlcindia.hibernate;

import javax.persistence.*;

@Entity
@Table(name = "shippingaddress")
public class ShippingAddress {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "addId")
	private int addId;
	
	@Column(name = "street")
	private String street;
	
	@Column(name = "city")
	private String city;
	
	@Column(name = "state")
	private String state;
	
	@Column(name = "pin")
	private int pin;
	
	@OneToOne(mappedBy = "myaddress")
	private Order order;

	public ShippingAddress() {
	}

	public ShippingAddress(String street, String city, String state, int pin) {
		super();
		this.street = street;
		this.city = city;
		this.state = state;
		this.pin = pin;
	}

//Setters and Getters
	@Override
	public String toString() {
		return addId + "\t" + street + "\t" + city + "\t" + state + "\t" + pin;
	}
}