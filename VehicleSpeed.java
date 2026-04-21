package com.Lab7;

abstract class Vehicle
{
	float speed;
	
	abstract void speedtype();
	abstract void fueltype();
	abstract void MaxSpeed();
	
}

class Car extends Vehicle
{
	Car(float speed)
	{
		super();
		this.speed=speed;
	}
	
	public void speedtype()
	{
		System.out.println("Car is Superfast Vehicle ");
	}
	public void MaxSpeed()
	{
		System.out.println("It's Maximum speed is "+speed+"Km/hr");
	}
	public void fueltype()
	{
		System.out.println("It's fuel type is Diesal");
	}
	
}

class Scooter extends Vehicle
{
	Scooter(float speed)
	{
		super();
		this.speed=speed;
	}
	
	public void speedtype()
	{
		System.out.println("Scooter is fast Vehicle ");
	}
	public void MaxSpeed()
	{
		System.out.println("It's Maximum speed is "+speed+"Km/hr");
	}
	public void fueltype()
	{
		System.out.println("It's fuel type is Petrol");
	}
	
}

class Bicycle extends Vehicle
{
	Bicycle(float speed)
	{
		super();
		this.speed=speed;
	}
	
	public void speedtype()
	{
		System.out.println("Bicycle is Slow Vehicle ");
	}
	public void MaxSpeed()
	{
		System.out.println("It's Maximum speed is "+speed+"Km/hr");
	}
	public void fueltype()
	{
		System.out.println("No fuel Required");
	}
	
}

public class VehicleSpeed {

	public static void main(String[] args) {
		Vehicle v1=new Car(200.00f);
		v1.speedtype();
		v1.fueltype();
		v1.MaxSpeed();
		
		System.out.println();
		
		Vehicle v2=new Scooter(130.00f);
		v2.speedtype();
		v2.fueltype();
		v2.MaxSpeed();
		
		System.out.println();
		
		Vehicle v3=new Bicycle(30.00f);
		v3.speedtype();
		v3.fueltype();
		v3.MaxSpeed();
		
	}

}
