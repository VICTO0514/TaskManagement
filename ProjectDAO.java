package DAO;

import java.util.List;

import model.Project;
import model.User;

public interface ProjectDAO {
	
	boolean addProject(Project project);
    Project getProjectById(int projectId);
	List<Project> getProjectsByUserId(int userId);
	boolean updateProject(Project project);
	boolean deleteProject(int projectId);
	List<Project> getAllProjects(User currentUser);
	public List<Project> getProjectsCreatedBy(int adminId);
	Project getProjectByName(String name);
	
} 
