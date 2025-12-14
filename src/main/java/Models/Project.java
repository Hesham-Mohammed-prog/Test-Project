package Models;
/**
 *
 * @author 𝕐𝕠𝕦𝕤𝕤𝕚𝕗 𝔸𝕕𝕝𝕪
 */
public class Project {
    private String description;
    private int projectId;
    private String projectName;
    private String endDate;
    private double completionPercentage;
    private String startDate;

    public Project() {
    }

    public Project(String description, int projectId, String projectName, String endDate, double completionPercentage, String startDate) {
        this.description = description;
        this.projectId = projectId;
        this.projectName = projectName;
        this.endDate = endDate;
        this.completionPercentage = completionPercentage;
        this.startDate = startDate;
    }

    public String getDescription() {
        return description;
    }

    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getEndDate() {
        return endDate;
    }

    public double getCompletionPercentage() {
        return completionPercentage;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setCompletionPercentage(double completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

}
