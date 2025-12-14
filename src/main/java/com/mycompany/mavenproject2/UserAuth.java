/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;
import java.io.*;
import java.util.Scanner;
public class UserAuth {
    
   File users= new File("Data/users.txt");
    public String validateUser(String userId,String pass){
        if(!users.exists()){
            System.out.println("file not exits");
            return null;
        }
        try(Scanner readfile=new Scanner(users)){
            while(readfile.hasNext()){
                String line=readfile.nextLine();
                String []parts=line.split(",");
                if(parts.length!=3) continue;
                String fileUserId=parts[0].trim();
                String filePass=parts[1].trim();
                String role=parts[2].trim();
                if(filePass.equals(pass)&&fileUserId.equals(userId) ){
                    return role;
                }
            }
        }
        catch(FileNotFoundException e){
            System.out.println(e);
        }
        return null;
    }
    
}
