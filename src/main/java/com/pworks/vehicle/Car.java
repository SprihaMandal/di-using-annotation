package com.pworks.vehicle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Car implements Vehicle {

	@Value("${vehicle.passcode}")
	private int passCode;

	public int getPassCode() {
		return passCode;
	}

//	public void setPassCode(int passCode) {
//		this.passCode = passCode;
//	}

	// @Autowired
	private Discount discount; // field injection

	Car() {

	}

//	@Autowired
//	Car(Discount discount) { //constructor injection
//		this.discount = discount;
//	}

	@Autowired
	@Qualifier("newYearDiscount")
	public void setDiscount(Discount discount) { // setter injection
		this.discount = discount;
	}

	@Override
	public void start() {
		System.out.println("Car Starting ....");

	}

	@Override
	public void getDiscount() {
		discount.getDiscount();

	}

}
