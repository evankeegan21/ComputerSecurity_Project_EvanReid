/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.InputMismatchException;
import java.util.Scanner;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author user
 */
public class Project {
    public static void main(String[] args)
    {
     
     Scanner keyboard = new Scanner(System.in);   
     while(true) 
     {

      try 
      {
        
        int choice = 0;
        
        System.out.println("-------MENU--------");
        System.out.println();
        System.out.println("1. Encrypt a file ");
        System.out.println();
        System.out.println("2. Decrypt a file ");
        System.out.println();
        System.out.println("3. Exit");
       
        
        System.out.println("Please Choose An Option From The Menu :");
        choice = keyboard.nextInt();
        keyboard.nextLine();        
                
        if(choice == 1)
        {
            System.out.println("Enter File Name : ");
            String fileName = keyboard.nextLine();

            encryptFile(fileName);
        }
        
        else if(choice == 2)
        {
            System.out.println("Enter File Name : ");
            String fileName = keyboard.nextLine();
            
            System.out.println();
            
            System.out.println("Enter Key To Decrypt File : ");
            String key = keyboard.nextLine();
            
            if(isKeyValid(key))
            {
                decryptFile(fileName , key);
            }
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
            System.out.println("Please enter A Valid Menu Number Option !");
            keyboard.nextLine();
        }
        
         catch(FileNotFoundException e)
        {
          System.out.println("File Not Found Please Double Check File Name Is Correct !");  
        }
        
        catch (IOException e)
        {
            System.out.println("Error Occured When Reading Or Writing The File !");
        }
      
        catch(BadPaddingException e)
        {
            System.out.println("This Key Does Not Work For The File You Want To Decrypt !");
            System.out.println();
            System.out.println("Use The Key Provided To You When Encrypting !");
        }
      
      
        catch(Exception e)
        {
            System.out.println("Error Occured Please Try Again !");
        }
      
         }
         
    }
    
    
    public static void encryptFile(String fileName) throws Exception
    {
        File inputFile = new File(fileName);
        Scanner input = new Scanner(inputFile);
        
        //reading file to show user the text before encrypting
        String text = "";
        while(input.hasNextLine())
        { 
            String beforeEncrypting = input.nextLine();
            System.out.println("Text Before Encrypting : "+beforeEncrypting);
            text += beforeEncrypting + "\n";
        }
        input.close();
        
        //creating secret key
        SecretKey secretkey = generateRandomKey(128);
        
        //converting key to text to print to user
        String keyAsText = Base64.getEncoder().encodeToString(secretkey.getEncoded());
    
  
        //converting text to bytes for encryption
        byte[] fileBytes = text.getBytes();
        
        //AES CIPHER INSTANCE 
        Cipher cipher = Cipher.getInstance("AES");
        
        
        cipher.init(Cipher.ENCRYPT_MODE ,secretkey);
        
        
        //start encryption
        byte [] encryptedBytes = cipher.doFinal(fileBytes);
       
        
        //encode this encryption data in base64 format for better readability 
        String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
  
       
        //saving encrypted text to new file called encrypted.txt
        FileWriter myWriter = new FileWriter("encrypted.txt");
        myWriter.write(encryptedText);
        myWriter.close();
      
        //showing where file was saved
        System.out.println("File has been encrypted and saved in the file : 'encrypted.txt' ");
        System.out.println();
        
        //printing key to user and warning them to write it down
        System.out.println("The Key As Text Is : "+keyAsText);
        System.out.println();
        System.out.println("Make Sure To Write This Key Down!!!");
    
    }
    
    
    
    public static void decryptFile(String fileName , String key ) throws Exception
    {
        File inputFile = new File(fileName);
        Scanner input = new Scanner(inputFile);
        
        String text = "";
        while(input.hasNextLine())
        {
            
            String beforeDecrypting = input.nextLine();
            System.out.println("Text Before Decrypting : "+beforeDecrypting);
            text += beforeDecrypting;
            
        }
        input.close();
        
        //decoding the encrypted text back into bytes
        byte[] decodedBytes = Base64.getDecoder().decode(text);
        
        //decoding key into bytes
        byte[] keyBytes = Base64.getDecoder().decode(key);
        
        //convurting de key bytes back into AES
        SecretKey secretkey = new SecretKeySpec(keyBytes , "AES");
        
        //AES CIPHER INSTANCE 
        Cipher cipher = Cipher.getInstance("AES");
        
        
        cipher.init(Cipher.DECRYPT_MODE ,secretkey);
        
        
        //start decryption
        byte [] decryptedBytes = cipher.doFinal(decodedBytes);
        
        //converting decrypted bytes into string of text
        String decryptedText = new String(decryptedBytes);
        
        //saving decrypted text to new file called decrypted.txt
        FileWriter myWriter = new FileWriter("decrypted.txt");
        myWriter.write(decryptedText);
        myWriter.close();
      
        //showing where file was saved
        System.out.println("File has been decrypted and saved in the file : 'decrypted.txt' ");
        System.out.println();
        
        //printing the decrypted text 
        System.out.println("The Decrypted Text Is : "+decryptedText);
        System.out.println();
        
       
    }
    
    public static SecretKey generateRandomKey(int n) throws NoSuchAlgorithmException
    {
       //key generator that generates aes keys
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        
        //key size of n bits
        keyGenerator.init(n);
        
        //generate a random key
        SecretKey key = keyGenerator.generateKey();
        
        
        return key;
    }
    
    public static boolean isKeyValid(String key)
    {
        boolean keyValid = true;
        if(key.isBlank())
        {
            System.out.println("Key Is Blank ! ");
            return keyValid = false;
        }
        
        if(key.length() != 24)
        {
            System.out.println("Key Length Is Not 24 , Key Is Invalid !");
            return  keyValid = false;
        }
        
        try
        {
           byte[] decodedBytes = Base64.getDecoder().decode(key); 
           if(decodedBytes.length  != 16)
           {
             System.out.println("Bytes are not length 16 meaning it is not a valid key !");
              return keyValid = false;
           }
        }
        
        catch(IllegalArgumentException e)
        {
            System.out.println("Invalid Key Format : Please Copy The Exact Key And Format Shown To You !");
            return keyValid = false;
        }
        
        return keyValid;
        
    }
    
}
