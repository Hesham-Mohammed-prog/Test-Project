package Models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class VacationRequest {
    private int requestId;
    private String dayFrom;
    private String dayTo;
    private String reason;
    private String state = "Pending";
    private int employeeId;
    private String employeeName;

    public VacationRequest() {
        this.dayFrom = "N/A";
        this.dayTo = "N/A";
    }

    public VacationRequest(int requestId, String employeeName, String dayFrom, String dayTo, String reason, String state) {
        this.requestId = requestId;
        this.employeeName = employeeName;
        this.dayFrom = (dayFrom == null || dayFrom.isEmpty()) ? "N/A" : dayFrom;
        this.dayTo = (dayTo == null || dayTo.isEmpty()) ? "N/A" : dayTo;
        this.reason = reason;
        this.state = state;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getDayFrom() {
        return dayFrom;
    }

    public void setDayFrom(String dayFrom) {
        this.dayFrom = (dayFrom == null || dayFrom.isEmpty()) ? "N/A" : dayFrom;
    }

    public String getDayTo() {
        return dayTo;
    }

    public void setDayTo(String dayTo) {
        this.dayTo = (dayTo == null || dayTo.isEmpty()) ? "N/A" : dayTo;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String toFileString() {
        String safeReason = (reason == null) ? "" : reason.replace(",", ";");
        return requestId + "," + employeeName + "," + safeReason + "," +
               dayFrom + "," + dayTo + "," + state + "," + employeeId;

    }

    public static VacationRequest fromFileString(String line) {
        String[] data = line.split(",", 7);

        int reqId = Integer.parseInt(data[0]);
        String employeeName = data[1];
        String reason = data[2];
        String dayFrom = data[3];
        String dayTo = data[4];
        String state = (data.length > 5 && !data[5].isEmpty()) ? data[5] : "Pending";
        int empId = (data.length > 6) ? Integer.parseInt(data[6]) : 0;

        VacationRequest req = new VacationRequest(reqId, employeeName, dayFrom, dayTo, reason, state);
        req.setEmployeeId(empId);
        return req;
    }


    public static void saveNewRequest(VacationRequest req) throws IOException {
        String path = "Data/vacations.txt";
        int nextId = 1;
        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                VacationRequest r = VacationRequest.fromFileString(l);
                if (r.getRequestId() >= nextId) nextId = r.getRequestId() + 1;
            }
        } catch (IOException e) {
        }
        req.setRequestId(nextId);
        String line = req.toFileString();
        Files.write(Paths.get(path), (System.lineSeparator() + line).getBytes(),
                java.nio.file.StandardOpenOption.CREATE,
                java.nio.file.StandardOpenOption.APPEND);
    }

    public static void updateState(int requestId, String newState) throws IOException {
        String path = "Data/vacations.txt";
        List<String> lines = Files.readAllLines(Paths.get(path));
        for (int i = 0; i < lines.size(); i++) {
            String l = lines.get(i);
            if (l.trim().isEmpty()) continue;
            VacationRequest r = VacationRequest.fromFileString(l);
            if (r.getRequestId() == requestId) {
                r.setState(newState);
                lines.set(i, r.toFileString());
                break;
            }
        }
        Files.write(Paths.get(path), lines);
    }
}
