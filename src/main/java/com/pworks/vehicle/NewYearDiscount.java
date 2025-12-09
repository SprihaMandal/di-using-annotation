package com.pworks.vehicle;

import org.springframework.stereotype.Component;

@Component
public class NewYearDiscount implements Discount {

	@Override
	public void getDiscount() {
		System.out.println("5% off!");
		
	}

}
