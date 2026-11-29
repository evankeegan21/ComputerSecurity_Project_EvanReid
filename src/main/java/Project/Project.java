/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

import java.io.File;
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
     
     while(true) 
     {

      try 
      {
        Scanner keyboard = new Scanner(System.in);
        int choice = 0;
        
        System.out.println("-------MENU--------");
        System.out.println("1. Encrypt a file ");
        
        System.out.println("2. Decrypt a file ");
      
        System.out.println("3. Exit");
       
        
        System.out.println("Please Choose An Option From The Menu :");
        choice = keyboard.nextInt();
        keyboard.nextLine();        
                
        if(choice == 1)
        {
            System.out.println("Enter File Name : ");
            String fileName = keyboard.next();

            encryptFile(fileName);
        }
        
        else if(choice == 2)
        {
            System.out.println("Enter File Name : ");
            String fileName = keyboard.nextLine();
            
            
            
            System.out.println("Enter Key To Decrypt File : ");
            String key = keyboard.nextLine();
            
            decryptFile(fileName , key);
        }
        
        else if(choice == 3)
        {
            System.out.println("GoodBye!");
            break;
        }
        
        else
        {
            System.out.println("This option is invalid please choose a valid menu option !");
        }
        
      }
      
        catch(InputMismatchException e)
        {
            System.out.println("Please enter A Valid Menu Number Option ");
        }
        
        catch (IOException e)
        {
            System.out.println("An error Occurred");
        }
      
      
         }
         
    }
    
    
    public static String encryptFile(String fileName) throws IOException
    {
        File inputFile = new File(fileName);
        Scanner input = new Scanner(inputFile);
        
        while(input.hasNextLine())
        {
            
            String beforeEncrypting = input.nextLine();
            System.out.println("Text Before Encrypting : "+beforeEncrypting);
            
            
        }
        
        
        return fileName;
    }
    public static String decryptFile(String fileName , String key ) throws IOException
    {
        File inputFile = new File(fileName);
        Scanner input = new Scanner(inputFile);
        
        while(input.hasNextLine())
        {
            
            String beforeDecrypting = input.nextLine();
            System.out.println("Text Before Decrypting : "+beforeDecrypting);
            
            
            
        }
        return fileName;
    }
}
