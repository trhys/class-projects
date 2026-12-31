/*
 * CS 109 Implementing Arrays, Classes, & Methods

 * This program calculates the area and volume of shapes
 * (e.g., rectangles, cubes, cylinders, spheres)
 * 
 * The command line prompts the user to select a shape
 * and then enter the required dimensions to calculate the area & volume.
 * 
 * Units are arbitrary and assume consistent units for all dimensions.
 * 
 * Each shape implements the Shape interface 
 * and overrides the getArea() and getVolume() methods.
 * 
 */

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        while (true) { 
            // command line prints this menu to give options to the user
            System.out.println("Select a shape:");
            System.out.println("1. Rectangle");
            System.out.println("2. Cube");
            System.out.println("3. Cylinder");
            System.out.println("4. Sphere");
            System.out.print("Enter your choice: ");

            // read the user's choice from the command line
            Scanner scanner = new Scanner(System.in);
            int choice = scanner.nextInt();

            /* switches on user input and gets required dims for each shape
            * 
            * each branch calls the appropriate constructor based on the selection
            * and prints the resulting area and volume.
            * 
            * will reprompt until valid selections are made before closing the
            * program.
            */
            Shape shape;
            switch (choice) {
                // rectangle: prompts to enter length and width
                case 1:
                    System.out.print("Enter the length: ");
                    double length = scanner.nextDouble();
                    System.out.print("Enter the width: ");
                    double width = scanner.nextDouble();
                    shape = new Rectangle(length, width);
                    break;

                // cube: prompts to enter side length
                case 2:
                    System.out.print("Enter the side length: ");
                    double side = scanner.nextDouble();
                    shape = new Cube(side);
                    break;

                // cylinder: prompts to enter radius and height
                case 3:
                    System.out.print("Enter the radius: ");
                    double radius = scanner.nextDouble();
                    System.out.print("Enter the height: ");
                    double height = scanner.nextDouble();
                    shape = new Cylinder(radius, height);
                    break;

                // sphere: prompts to enter radius
                case 4:
                    System.out.print("Enter the radius: ");
                    radius = scanner.nextDouble();
                    shape = new Sphere(radius);
                    break;

                // default case handles invalid choice
                default:
                    System.out.println("Invalid choice.");
                    break;
            }

// todo: fix this here
            if (shape != null) {
                System.out.println("Area: " + shape.getArea());
                System.out.println("Volume: " + shape.getVolume());
                return;
            } else {
                System.out.println("No shape created due to invalid choice. Try again.\n");
            }
        }
    }
}

// interface for all shapes, defining methods to get area and volume
interface Shape {
    double getArea();
    double getVolume();
}

class Rectangle implements Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getVolume() {
        return 0; // Rectangle has no volume (is 2D)
    }
}

class Cube implements Shape {
    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return 6 * side * side;
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }
}
class Cylinder implements Shape {
    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }
}

class Sphere implements Shape {
    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
}