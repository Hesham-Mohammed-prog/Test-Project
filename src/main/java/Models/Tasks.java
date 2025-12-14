package Models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;


public class Tasks {

    private String  taskId;
    private int employeeId;
    private String taskName;
    private int projectId;
    private String status = "Not Completed";

    public Tasks() {}

    public Tasks(String  taskId, int employeeId, String taskName, int projectId) {
        this.taskId = taskId;
        this.employeeId = employeeId;
        this.taskName = taskName;
        this.projectId = projectId;
    }

    public String  getTaskId() {
        return taskId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getTaskName() {
        return taskName;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setTaskId(String  taskId) {
        this.taskId = taskId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String toFileString() {
        return taskId + "," +
                taskName + "," +
                employeeId + "," +
                projectId + "," +
                status;
    }


    public static Tasks fromFileString(String line) {
        String[] data = line.split(",");
        Tasks t = new Tasks(
            data[0],                      
            Integer.parseInt(data[2]),     
            data[1],                       
            Integer.parseInt(data[3])      
        );
        if (data.length > 4) {
            t.setStatus(data[4]);
        } else {
            t.setStatus("Not completed"); 
        }
        return t;
    }

    
    
    public boolean isCompleted() {
        return "completed".equalsIgnoreCase(status);
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public static void updateStatus(String taskId, String newStatus) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get("Data/tasks.txt"));
        for (int i = 0; i < lines.size(); i++) {
            Tasks t = Tasks.fromFileString(lines.get(i));
            if (t.getTaskId().equals(taskId)) {
                t.setStatus(newStatus);
                lines.set(i, t.toFileString());
                break;
            }
        }
        Files.write(Paths.get("Data/tasks.txt"), lines);
    }

}
