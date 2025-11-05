package service;

import java.util.List;
import model.Project;
import model.User;

public interface ProjectService {
	
	void addProject(Project project);
	Project findProjectById(int projectId);
	void updateProject(Project project);
	void deleteProject(int projectId);
	List<Project> listAllProjects(User requester);
	Project getProjectByName(String name);
}
