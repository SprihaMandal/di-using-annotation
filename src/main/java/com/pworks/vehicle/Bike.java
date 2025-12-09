package com.pworks.vehicle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Bike implements Vehicle {

	@Autowired
	@Qualifier("newYearDiscount")
	private Discount discount;

	Bike() {

	}

//	@Autowired
//	Bike(@Qualifier("matchDiscount") Discount discount) {
//		this.discount = discount;
//	}

	
	@Override
	public void start() {
		System.out.println("Bike Starting ....");
		
	}

	@Override
	public void getDiscount() {
		discount.getDiscount();
		
	}

}
