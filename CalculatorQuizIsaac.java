/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator.quiz.isaac;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class CalculatorQuizIsaac {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();

        
        if (radius <= 0) {
            System.out.println("Invalid radius.");
        } else {
            
            double area = Math.PI * radius * radius;
            double circumference = 2 * Math.PI * radius;

            
            System.out.println("Area of the circle: " + area);
            System.out.println("Circumference of the circle: " + circumference);
        }
        
    }
    
}
