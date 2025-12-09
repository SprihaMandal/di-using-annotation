package com.pworks.vehicle;

import org.springframework.stereotype.Component;

@Component
public class MatchDiscount implements Discount {

	@Override
	public void getDiscount() {
		System.out.println("1% discount on everything!!");
		
	}

}
