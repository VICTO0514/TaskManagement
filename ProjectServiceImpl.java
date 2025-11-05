package serviceImpl;

import java.util.ArrayList;
import java.util.List;

import DAO.ProjectDAO;
import DAO.ProjectUserDAO;
import model.Project;
import model.ProjectUser;
import model.User;
import service.ProjectService;

public class ProjectServiceImpl implements ProjectService {
	
	private final ProjectDAO projectDao;
	private final ProjectUserDAO projectUserDao;
	
	public ProjectServiceImpl(ProjectDAO projectDao, ProjectUserDAO projectUserDao) {
		this.projectDao = projectDao;
		this.projectUserDao = projectUserDao;
	}


	@Override
	public void addProject(Project project) {
		
		if(project.getProjectName() == null || project.getProjectName().isEmpty()) {
			System.out.println("Project name should not be empty");
			return;
		}
		if(project.getUserId() <= 0) {
			System.out.println("Invalid user Id for project.");
			return;
		}
		
		boolean added = projectDao.addProject(project);
		if(added) {
		System.out.println("Project added successfully");
		}else {
			System.out.println("Failed to add project.");
		}
		
	}

	
	@Override
	public Project findProjectById(int projectId) {
		return projectDao.getProjectById(projectId);
	}

	
	@Override
	public void updateProject(Project project) {
		
		if(project.getProjectId() <= 0) {
			System.out.println("Invalid Project Id.");
			return;
		}
		
		boolean updated = projectDao.updateProject(project);
		if(updated) {
		System.out.println("Project updated successfully!");
		}else {
			System.out.println("Failed to update project.");
		}
	}

	
	@Override
	public void deleteProject(int projectId) {
		projectDao.deleteProject(projectId);
		System.out.println("Project deleted successfully!");
	}

	
	@Override
	public List<Project> listAllProjects(User requester) {
			
			 if (requester.getIsGlobalAdmin()) {
			        return projectDao.getAllProjects(requester);
			 } 
			 if ("ADMIN".equalsIgnoreCase(requester.getRole())) {
			        return projectDao.getProjectsByUserId(requester.getUserId());
			 } 
			 else {
			    	List<ProjectUser> assigned = projectUserDao.getProjectByUsers(requester.getUserId());
			        List<Project> projects = new ArrayList<>();
			        
			        for (ProjectUser p : assigned) {
			            Project project = projectDao.getProjectById(p.getProjectId());
			            if (project != null) {
			                projects.add(project);
			            }
	    	        }
			        return projects;
	            }
	}


	@Override
	public Project getProjectByName(String name) {
	    return projectDao.getProjectByName(name);
	}
}

