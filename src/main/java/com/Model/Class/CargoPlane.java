package com.Model.Class;

import com.Plane.Interfacce.Plane;

public class CargoPlane implements Plane {

	@Override
	public void takeOff() {
		
		System.out.println("CargoPlane took off");
		System.out.println();
	}

	@Override
	public void flying() {
		
		System.out.println("CargoPlane is Flying");
		System.out.println();
	}

	@Override
	public void landed() {
		System.out.println("CargoPlane has Landed Sucessfully");
		System.out.println();
	}
}
