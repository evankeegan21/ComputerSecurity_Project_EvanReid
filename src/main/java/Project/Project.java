/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class Project {
    public static void main(String[] args)
    {
         while (true) {

      try {
        Scanner keyboard = new Scanner(System.in);
        int choice = 0;
        
        System.out.println("-------MENU--------");
        System.out.println("1. Encrypt a file ");
        
        System.out.println("2. Decrypt a file ");
      
        System.out.println("3. Exit");
       
        
         System.out.println("Please Choose An Option From The Menu :");
         choice = keyboard.nextInt();
                
                
        if(choice == 1)
        {
             System.out.println("Enter file name : ");
             String fileName = keyboard.next();

             
        }
        
        else if(choice == 2)
        {
            
        }
        
        else
        {
            
        }
        
      }
      
       catch(InputMismatchException e)
            {
                System.out.println("Please enter A Valid Menu Number Option ");
            }
         catch (IOException e) {
                System.out.println("An error Occurred");
            }   
         }
         
    }
}
