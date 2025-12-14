package Models;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class penalties {

    public boolean validateTaskEmployeeMatch(String taskId, String employeeId) {

        File file = new File( "Data/tasks.txt");

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length < 2) continue;

                String fileTaskId = data[0].trim();
                String fileEmployeeId = data[1].trim();

                if (fileTaskId.equals(taskId)) {
                    return fileEmployeeId.equals(employeeId);
                }
            }

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    public boolean savePenaltyToFile(int penaltyId,
                                     String employeeId,
                                     String taskId,
                                     String reason,
                                     double amount) {

        File file = new File( "Data/penalties.txt");

        try (PrintWriter pw = new PrintWriter(new FileWriter(file, true))) {

            pw.println(
                    penaltyId + "," +
                    employeeId + "," +
                    taskId + "," +
                    reason.replace(",", " ") + "," +
                    amount
            );
            return true;

        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean deletePenaltyFromFile(String penaltyId) {
    File file = new File("Data/penalties.txt");
    File tempFile = new File("Data/penalties_temp.txt");
    
    boolean found = false;
    
    try (Scanner sc = new Scanner(file);
         PrintWriter pw = new PrintWriter(new FileWriter(tempFile))) {
        
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            
            if (line.isEmpty()) {
                continue;
            }
            
            String[] data = line.split(",");
            if (data.length < 1) {
                pw.println(line);
                continue;
            }
            
            String filePenaltyId = data[0].trim();
            
            // If this is NOT the penalty to delete, write it to temp file
            if (!filePenaltyId.equals(penaltyId)) {
                pw.println(line);
            } else {
                found = true; // Mark that we found and skipped this penalty
            }
        }
        
    } catch (Exception e) {
        return false;
    }
    
    // Replace original file with temp file
    if (found) {
        if (file.delete()) {
            return tempFile.renameTo(file);
        }
    }
    
    tempFile.delete(); // Clean up temp file if operation failed
    return found;
}
   
    

}
