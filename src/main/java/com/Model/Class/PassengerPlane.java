package com.Model.Class;

import com.Plane.Interfacce.Plane;

public class PassengerPlane implements Plane{
	
	@Override
	public void takeOff() {
		
		System.out.println("PassengerPlane took off");
		System.out.println();
	}

	@Override
	public void flying() {
		
		System.out.println("PassengerPlane is Flying");
		System.out.println();
	}

	@Override
	public void landed() {
		System.out.println("PassengerPlane has Landed Sucessfully");
		System.out.println();
	}

}
