/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz2isaac;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Quiz2isaac {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter today's temperature in Celsius: ");
        double temperature = input.nextDouble();
        
        
        if(temperature < 0) {
            System.out.println("Freezing point.");
        } else if (temperature <= 25) {
            System.out.println("Normal weather.");
        } else {
            System.out.println("Hot weather.");
        }

        input.close();
    }
    
}
