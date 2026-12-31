package com.Model.Class;

import com.Plane.Interfacce.Plane;

public class FighterPlane  implements Plane{

	@Override
	public void takeOff() {
		
		System.out.println("FighterPlane took off");
		System.out.println();
	}

	@Override
	public void flying() {
		
		System.out.println("FighterPlane is Flying");
		System.out.println();
	}

	@Override
	public void landed() {
		System.out.println("FighterPlane has Landed Sucessfully");
		System.out.println();
	}

}
