package serviceImpl;

import java.util.List;

import DAO.ProjectDAO;
import DAO.ProjectUserDAO;
import DAO.UserDAO;
import model.Project;
import model.ProjectUser;
import model.User;
import service.ProjectUserService;

public class ProjectUserServiceImpl implements ProjectUserService {
	
	private ProjectUserDAO projectUserDAO;
	private UserDAO userDAO;
	private ProjectDAO projectDAO;
	
	public ProjectUserServiceImpl(ProjectUserDAO projectUserDAO, UserDAO userDAO, ProjectDAO projectDAO) {
		this.projectUserDAO = projectUserDAO;
		this.userDAO = userDAO;
		this.projectDAO = projectDAO;
	}

	@Override
	public void assignUserToProject(User requester, ProjectUser projectUser) {
		
		User u = userDAO.getUserById(projectUser.getUserId());
		if(requester.getIsGlobalAdmin() && !"ADMIN".equalsIgnoreCase(requester.getRole())) {
			System.out.println("Access denied. only ADMIN can assign users to projects!");
			return;
		}
		
		if(u == null) {
			System.out.println("User not found.");
			return;
		}
		Project p = projectDAO.getProjectById(projectUser.getProjectId());
		if(p == null) {
			System.out.println("Project not found.");
			return;
		}
		if(!requester.getIsGlobalAdmin()){
			if(u.getCreatedBy() != requester.getUserId()){
		        System.out.println("Access denied! ADMIN can assign only users he created");
		        return;
		    }
			if (p.getCreatedBy() != requester.getUserId()) {
	            System.out.println("Access denied! You can assign users only to your own project");
	            return;
	        }
		}
		if(projectUser.getRoleInProject() == null || projectUser.getRoleInProject().isEmpty()) {
			System.out.println("Role in project cannot be empty.");
			return;
		}
		
		if(projectUserDAO.assignUserToProject(projectUser)) {
			System.out.println("User assigned successfully!");
		}
		else {
			System.out.println("Failed to assign user.");
		}
	}
	

	@Override
	public void listUsersByProject(int projectId) {
		
		List<ProjectUser> list = projectUserDAO.getUsersByProject(projectId);
		if(list.isEmpty()) {
			System.out.println("No users in this project!");
			return;
		}
		
		list.forEach(System.out::println);
	}


	@Override
	public void listProjectsByUser(int userId) {
		
		List<ProjectUser> list = projectUserDAO.getProjectByUsers(userId);
		
		if(list.isEmpty()) {
			System.out.println("This user is not part of any projects.");
		}
		
		list.forEach(System.out::println);
	}
	
	
	@Override
	public void updateUserRole(int projectId, int userId, String roleInProject) {
		
		if(roleInProject == null || roleInProject.isEmpty()) {
			System.out.println("Role cannot be empty.");
			return;
		}
		
		if(projectUserDAO.updateUserRoleinProject(projectId,userId,roleInProject)) {
			System.out.println("User Role updated successfully!");
		}
		else {
			System.out.println("Failed to update Role.");
		}
	}

	
	@Override
	public void removeUser(User requester,int projectId, int userId) {

	    if(!requester.getIsGlobalAdmin() && !"ADMIN".equalsIgnoreCase(requester.getRole())){
	        System.out.println("Access denied. Only ADMIN or GLOBAL_ADMIN can remove users from projects!");
	        return;
	    }
	    Project p = projectDAO.getProjectById(projectId);
	    if(p == null){
	        System.out.println("Project not found.");
	        return;
	    }
	    if(!requester.getIsGlobalAdmin() && p.getCreatedBy() != requester.getUserId()){
	        System.out.println("Access denied! ADMIN can remove users only from his own project");
	        return;
	    }
		if(projectUserDAO.deleteUserFromProject(projectId,userId)) {
			System.out.println("User removed successfully!");
		}
		else {
			System.out.println("Failed to remove user.");
		}
	}
}
