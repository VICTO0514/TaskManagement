package model;

public class Project {
	
	private int projectId;
	private String projectName;
	private String description;
	private String status;
	private int userId;
	private int createdBy;
	
	public Project() {}
	
	public Project(int projectId, String projectName, String description, String status, int userId,int createdBy) {
		this.projectId = projectId;
		this.projectName = projectName;
		this.description = description;
		this.status = status;
		this.userId = userId;
		this.createdBy = createdBy;
	}
	
	public int getProjectId() {
		return projectId;
	}
	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
	
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public int getCreatedBy() {
		return userId;
	}
	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}
	
	public String toString() {
		return "Project Id: " + projectId + ", Project Name: " + projectName + ", Description: " + description + ", Status: " + status + ", Owner Id: "+userId;
	}
}