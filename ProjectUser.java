package model;

import java.time.LocalDateTime;

public class ProjectUser {
	
	private int projectUserId;
	private int projectId;
	private int userId;
	private String roleInProject;
	private LocalDateTime assignedAt;
	
	public ProjectUser() {}
	
	public ProjectUser(int projectUserId,int projectId,int userId,String roleInProject,LocalDateTime assignedAt) {
		this.projectUserId = projectUserId;
		this.projectId = projectId;
		this.userId = userId;
		this.roleInProject = roleInProject;
		this.assignedAt = assignedAt;
	}
	
	public ProjectUser(int projectId,int userId,String roleInProject) {
		this.projectId = projectId;
		this.userId = userId;
		this.roleInProject = roleInProject;
	}
	
	    public int getId() { 
		    return projectUserId; 
	    }
	    public void setId(int projectUserId) { 
	    	this.projectUserId = projectUserId; 
	    }

	    public int getProjectId() { 
	    	return projectId; 
	    }
	    public void setProjectId(int projectId) { 
	    	this.projectId = projectId; 
	    }

	    public int getUserId() { 
	    	return userId; 
	    }
	    public void setUserId(int userId) { 
	    	this.userId = userId; 
	    }

	    public String getRoleInProject() { 
	    	return roleInProject; 
	    }
	    public void setRoleInProject(String roleInProject) { 
	    	this.roleInProject = roleInProject; 
	    }

	    public LocalDateTime getAssignedAt() { 
	    	return assignedAt; 
	    }
	    public void setAssignedAt(LocalDateTime assignedAt) { 
	    	this.assignedAt = assignedAt; 
	    }

	    @Override
	    public String toString() {
	        return "ProjectUser Id=" + projectUserId + ", Project Id=" + projectId
	        		+ ", User Id=" + userId+ ", Role In Project=" + roleInProject + ", Assigned At=" + assignedAt;
	    }
}
