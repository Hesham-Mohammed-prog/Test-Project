package Models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.nio.file.StandardOpenOption;

public class Attendance {

    private int attendanceNo;
    private String enterTime;
    private String exitTime;
    private String date;
    private int employeeId;

    public Attendance() {

    }

    public void setAttendanceNo(int attendanceNo) {
        this.attendanceNo = attendanceNo;
    }

    public int getAttendanceNo() {
        return this.attendanceNo;
    }

    public void setEnterTime(String enterTime) {
        this.enterTime = enterTime;
    }

    public String getEnterTime() {
        return this.enterTime;
    }

    public void setExitTime(String exitTime) {
        this.exitTime = exitTime;
    }

    public String getExitTime() {
        return this.exitTime;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return this.date;
    }

    public void setEmployeeID(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getEmployeeID() {
        return this.employeeId;
    }

    public String toFileString() {
        return attendanceNo + "," + employeeId + "," + date + ","
                + (enterTime == null ? "" : enterTime) + ","
                + (exitTime == null ? "" : exitTime);
    }

    public static Attendance fromFileString(String line) {
        String[] data = line.split(",", -1);
        Attendance a = new Attendance();
        a.attendanceNo = Integer.parseInt(data[0]);
        a.employeeId = Integer.parseInt(data[1]);
        a.date = data[2];
        a.enterTime = data.length > 3 ? data[3] : "";
        a.exitTime = data.length > 4 ? data[4] : "";
        return a;
    }

    public static void saveCheckIn(Attendance att) throws IOException {
        String path = "Data/attendance.txt";
        int nextId = 1;

        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            for (String l : lines) {
                if (l.trim().isEmpty()) {
                    continue;
                }
                Attendance a = fromFileString(l);
                if (a.attendanceNo >= nextId) {
                    nextId = a.attendanceNo + 1;
                }
            }
        } catch (IOException e) {
        }

        att.attendanceNo = nextId;
        Files.write(
                Paths.get(path),
                (System.lineSeparator() + att.toFileString()).getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    public static void saveCheckOut(int empId, String date, String exitTime) throws IOException {
        String path = "Data/attendance.txt";
        List<String> lines = Files.readAllLines(Paths.get(path));

        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).trim().isEmpty()) {
                continue;
            }
            Attendance a = fromFileString(lines.get(i));
            if (a.employeeId == empId
                    && a.date.equals(date)
                    && (a.exitTime == null || a.exitTime.isEmpty())) {

                a.exitTime = exitTime;
                lines.set(i, a.toFileString());
                break;
            }
        }
        Files.write(Paths.get(path), lines);
    }

}
