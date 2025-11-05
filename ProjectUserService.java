package service;

import model.ProjectUser;
import model.User;

public interface ProjectUserService {
	
	void assignUserToProject(User requester, ProjectUser projectUser);
	void listUsersByProject(int projectId);
	void listProjectsByUser(int userId);
	void updateUserRole(int projectId, int userId, String roleInProject);
	void removeUser(User requester, int projectId, int userId);
}
