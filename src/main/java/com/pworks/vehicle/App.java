package com.pworks.vehicle;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		System.out.println("----VEHICLE SHOP-------");
		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml")) {
			Vehicle vehicle = context.getBean("car",Vehicle.class);
			Vehicle vehicle1 = context.getBean("car",Vehicle.class);
		System.out.println(vehicle==vehicle1);

			vehicle.start();
			vehicle.getDiscount();
//			System.out.println(vehicle.getPassCode());
		} catch (BeansException e) {
			e.printStackTrace();
		}
	}

}
