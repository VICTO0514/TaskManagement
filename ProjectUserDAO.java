package DAO;

import java.util.List;

import model.ProjectUser;

public interface ProjectUserDAO {
	
	boolean assignUserToProject(ProjectUser projectUser);
	List<ProjectUser> getUsersByProject(int projectId);
	List<ProjectUser> getProjectByUsers(int userId);
	boolean updateUserRoleinProject(int projectId, int userId, String newRole);
	boolean deleteUserFromProject(int projectId, int userId);
	
}
