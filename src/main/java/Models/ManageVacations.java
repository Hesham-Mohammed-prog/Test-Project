package Models;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManageVacations {

    File users = new File("Data/vacations.txt");

    public List<String[]> loadAllVacations() {
        List<String[]> tasksList = new ArrayList<>();

        try (Scanner reader = new Scanner(users)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");

                if (parts.length < 7) continue;

                String requestId   = parts[0].trim();
                String employeeName= parts[1].trim();
                String reason      = parts[2].trim();
                String from        = parts[3].trim();
                String to          = parts[4].trim();
                String state       = parts[5].trim();
                String employeeId  = parts[6].trim();

                tasksList.add(new String[]{
                        employeeId,
                        employeeName,
                        reason,
                        from,
                        to
                });
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        return tasksList;
    }


    public void updateVacationStatus(String empId, String from, String to, String status) {

        File file = new File("Data/vacations.txt");
        List<String> updatedLines = new ArrayList<>();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) {
                    updatedLines.add(line);
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length >= 7
                        && parts[6].trim().equals(empId)
                        && parts[3].trim().equals(from)
                        && parts[4].trim().equals(to)) {

                    parts[5] = status;

                    line = String.join(",", parts);
                }

                updatedLines.add(line);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        try (java.io.PrintWriter writer = new java.io.PrintWriter(file)) {
            for (String l : updatedLines) {
                writer.println(l);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


}
