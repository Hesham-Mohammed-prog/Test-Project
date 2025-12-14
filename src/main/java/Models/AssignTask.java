package Models;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AssignTask {
    
    File users = new File("Data/users.txt");
    File projects = new File("Data/Projects.txt");
    File tasks = new File("Data/Tasks.txt");
   
    
    public boolean validateEmployeeId(String EmployeeId) {
        try (Scanner readfile = new Scanner(users)) {
            while (readfile.hasNext()) {
                String line = readfile.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    continue;
                }
                String fileUserId = parts[0].trim();
                if (fileUserId.equals(EmployeeId)) {
                    return true;
                }
            }
            return false;
 
        }
        catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    public boolean validateProjectId(String projectId) {
        
        try (Scanner readfile = new Scanner(projects)) {
            while (readfile.hasNext()) {
                String line = readfile.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 1) {
                    continue;
                }
                String fileProjectId = parts[0].trim();
                if (fileProjectId.equals(projectId)) {
                    return true;
                }
            }
            return false;
 
        }
        catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    public List<String[]> loadAllTasks() {
    List<String[]> tasksList = new ArrayList<>();
    
    try (Scanner reader = new Scanner(tasks)) {
        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            String[] parts = line.split(",");
            
            if (parts.length >= 4) {
                String taskId = parts[0].trim();
                String employeeId = parts[1].trim();
                String taskName = parts[2].trim();
                String projectId = parts[3].trim();
                
                tasksList.add(new String[]{taskId, taskName, employeeId, projectId});
            }
        }
    } catch (FileNotFoundException ex) {
        ex.printStackTrace();
    }
    
    return tasksList;
}
    
    public boolean writeTaskToFile(String taskId, String taskName, String employeeId, String projectId) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(tasks, true))) {
            writer.println(taskId + "," + employeeId + "," + taskName + "," + projectId);
            return true;
        } catch (IOException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteTaskFromFile(String taskId) {
        try {
            // Read all lines from file
            Scanner reader = new Scanner(tasks);
            StringBuilder content = new StringBuilder();
            boolean found = false;
            
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split(",");
                
                if (parts.length >= 1) {
                    String fileTaskId = parts[0].trim();
                    
                    // Skip the line with matching taskId
                    if (fileTaskId.equals(taskId)) {
                        found = true;
                        continue; // Don't add this line to content
                    }
                }
                
                content.append(line).append("\n");
            }
            reader.close();
            
            if (!found) {
                return false; // Task ID not found
            }
            
            // Write all content back to the same file (overwrite)
            PrintWriter writer = new PrintWriter(new FileWriter(tasks, false)); // false = overwrite
            writer.print(content.toString());
            writer.close();
            
            return true;
            
        } catch (IOException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}