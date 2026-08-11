/*
 * Assessment: Assignment 1
 * Student Name: Yassine Amraoui
 * Lab Professor Name: Dr. James Mwangi
 * Lab Section Number: 323
 * Due Date: 6 October 2024
 */

import java.util.Scanner;

/*
 * Class that takes radius and height as inputs, creates pyramid objects, 
 * and calls a worker method to calculate the volume of
 * a cylinder pyramid based on user inputs
 */
public class Driver {
		public static void main(String[] args){
		
		// initiate values of radius and height
		double radius = 0;
		double height = 0;
		double pyramidVolume;
		
		// Create a new Scanner object
		Scanner input = new Scanner(System.in);
			
		// Create a new Pyramid object
		Pyramid myPyramid = new Pyramid(radius, height);
		
		// Welcome message
		System.out.print("Welcome to the Cylinder Pyramid Calculator \n");
		System.out.print("Let's begin with the base cylinder \n");
		
		// Input radius of type double
		System.out.print("Enter the radius: ");
		radius = input.nextDouble();
		input.nextLine();

		// Input height of type double
		System.out.print("Enter the height: ");
		height = input.nextDouble();
		input.nextLine();
		
		// Call the setter methods for radius and height
		myPyramid.setRadius(radius);
		myPyramid.setHeight(height);
		
		// Assign pyramid volume calculator method to variable "pyramidVolume"
		pyramidVolume = myPyramid.calculatePyramidVolume(); // [1]
		
		// Call the method and print the result, then print program author name
		System.out.printf("The Total volume is: %.3f \n" , pyramidVolume);
		System.out.print("Program by Yassine Amraoui");
		}
}

// [1] F. Edward, “Circular Cylinder Calculator”, calculatorsoup.com. https://www.calculatorsoup.com/calculators/geometry-solids/cylinder.php (accessed Sep. 30, 2024)