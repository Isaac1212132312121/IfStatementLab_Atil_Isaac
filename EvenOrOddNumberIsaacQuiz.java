/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package even.or.odd.number.isaac.quiz;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class EvenOrOddNumberIsaacQuiz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.out);
        

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // check if even or odd
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
        
        
        
    }
    
}
