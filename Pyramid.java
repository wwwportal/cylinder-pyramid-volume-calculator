/*
 * Assessment: Assignment 1
 * Student Name: Yassine Amraoui
 * Lab Professor Name: Dr. James Mwangi
 * Lab Section Number: 323
 * Due Date: 6 October 2024
 */

/* 
 * class with an overloaded constructor, 
 * setters and getters for the radius and height of the base cylinder
 * and a worker method that calculates the volume of a cylinder pyramid
*/

public class Pyramid {
	private double radius;
	private double height;

	// Default constructor
	public Pyramid() {
	}

	// Overloaded constructor 
	// Construct a Pyramid object with specified radius and height arguments
	public Pyramid(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}

	// Get the radius of the base cylinder
	public double getRadius() {
		return radius;
	}

	// Set the radius of the base cylinder
	public void setRadius(double radius) {
		this.radius = radius;
	}

	// Get the height of each cylinder
	public double getHeight() {
		return height;
	}

	// Set the height of each cylinder
	public void setHeight(double height) {
		this.height = height;
	}

	// Calculate and return the volume of the cylinder pyramid
	public double calculatePyramidVolume() {
		double volume1 = ((Math.PI)*(Math.pow(radius, 2)))*height;
		double volume2 = ((Math.PI)*(Math.pow(radius*0.8, 2)))*height;
		double volume3 = ((Math.PI)*(Math.pow((radius*0.8)*0.8, 2)))*height;
		double totalVolume = volume1 + volume2 + volume3;
		return totalVolume;
		// [1]
	}
}
// [1] F. Edward, “Circular Cylinder Calculator”, calculatorsoup.com. https://www.calculatorsoup.com/calculators/geometry-solids/cylinder.php (accessed Sep. 30, 2024)