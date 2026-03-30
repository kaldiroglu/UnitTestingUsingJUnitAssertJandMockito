package org.javaturk.unittest.ch03.domain;

import org.javaturk.unittest.ch03.domain.ex.NegativeArgumentException;

/**
 * @author <a href="mailto:akin@javaturk.org">Akin Kaldiroglu</a>
 *         <p>
 *         For more info please
 * @see <a href="http://www.javaturk.org">http://www.javaturk.org</a>
 * @see <a href="http://www.selsoft.academy">http://www.selsoft.academy</a>
 *      </p>
 */
public class Car {
	private String make;
	private String model;
	private String year;
	private int speed;
	private int distance;
	
	public Car(String make, String model, String year, int speed, int distance) {
		this.make = make;
		this.year = year;
		this.model = model;
		this.year = year;
		this.speed = speed;
		this.distance = distance;
	}
	
	public double go(int newDistance) throws NegativeArgumentException {
		if(newDistance < 0)
			throw new NegativeArgumentException("Negative distance provided: " + newDistance);
		distance += newDistance;
		double period = (double )newDistance / speed;
		return period;
	}

	public void accelerate(int newSpeed) throws NegativeArgumentException {
		if(newSpeed < 0)
			throw new NegativeArgumentException("Negative speed provided: " + newSpeed);
		speed = newSpeed;
	}

	public void stop() {
		speed = 0;
	}

	public String getInfo() {
		String info = "Car Info: " + year + " " + make + " " + model + ". Distance: " + distance + " km. and traveling at " + speed + " kmph.";
		return info;
	}

	@Override
	public String toString() {
		String s = new String();
		s += "\nCar Info\n";
		s += "Make: " + make + "\n";
		s += "Model: " + model + "\n";
		s += "Year: " + year + "\n";
		s += "Distance: " + distance + "\n";
		s += "Speed: " + speed + " kmph. \n";
		return s;
	}
}