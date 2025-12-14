package Models;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DAO {

    private static final String FILE_PATH = "Data/Admin.txt";
    public List<Admin> getAllAdmins() {
        List<Admin> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 6) {
                    Admin admin = new Admin(
                        Integer.parseInt(data[0]),   
                        data[1],                    
                        data[2],                   
                        data[3],                   
                        data[4],                    
                        Boolean.parseBoolean(data[5]) 
                    );

                    list.add(admin);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading admins: " + e.getMessage());
        }

        return list;
    }
    public void saveAdmin(Admin admin) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(admin.toString());
            bw.newLine();
        } catch (Exception e) {
            System.out.println("Error saving admin: " + e.getMessage());
        }
    }
    public void updateAdmins(List<Admin> admins) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Admin admin : admins) {
                bw.write(admin.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error updating admins: " + e.getMessage());
        }
    }
}
