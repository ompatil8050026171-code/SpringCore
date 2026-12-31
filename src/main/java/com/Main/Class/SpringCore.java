package com.Main.Class;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.Model.Class.CargoPlane;
import com.Model.Class.FighterPlane;
import com.Model.Class.PassengerPlane;
import com.Plane.Interfacce.Plane;

public class SpringCore {

	public static void main(String[] args) {
		
		 ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		 
		 Plane p=context.getBean(CargoPlane.class);
		 
		 p.takeOff();
		 p.flying();
		 p.landed();
		 
		 p=context.getBean(PassengerPlane.class);
		 
		 p.takeOff();
		 p.flying();
		 p.landed();
		 
		 p=context.getBean(FighterPlane.class);
		 
		 p.takeOff();
		 p.flying();
		 p.landed();

	}

}
