/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class CompletedTask {
    File taskFile=new File("Data/tasks.txt");
    public ArrayList<String> findCompletedTask() throws FileNotFoundException {
        ArrayList<String> completedTasks=new ArrayList<>();
        try(Scanner readTaskFile = new Scanner(taskFile)){
            while(readTaskFile.hasNext()){
                String line=readTaskFile.nextLine();
                
                 if (line.isEmpty()) continue;
                 
                String[] taskData=line.split(",");
                
                if( taskData.length>=4){
                   String status;
                    if(taskData.length==5&&taskData[4].equalsIgnoreCase("completed")){
                           status = taskData[4].trim();
                    }
                    else{
                        status = "inprogress";
                    }
                     String fixedLine =
                            taskData[0] + "," +
                            taskData[1] + "," +
                            taskData[2] + "," +
                            taskData[3] + "," +
                            status;

                    completedTasks.add(fixedLine);
                                               
                }
            }
        }
        return  completedTasks;
    }
}
