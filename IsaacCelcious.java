/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package isaac.celcious;

import java.util.Scanner;


/**
 *
 * @author Student
 */
public class IsaacCelcious {

    /**
     * @param args the command line arguments
     */
    
        public class TemperatureEvaluator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user for today's temperature
        System.out.print("Enter today's temperature in Celsius: ");
        double temperature = input.nextDouble();

        // Check the conditions
        if (temperature < 0) {
            System.out.println("Freezing point.");
        } else if (temperature <= 25) {
            System.out.println("Normal weather.");
        } else {
            System.out.println("Hot weather.");
        }

        input.close();
    }
    
}
