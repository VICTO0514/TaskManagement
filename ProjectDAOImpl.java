package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DAO.ProjectDAO;
import model.Project;
import model.User;

public class ProjectDAOImpl implements ProjectDAO {
	
	private Connection con;
	
	public ProjectDAOImpl(Connection con) {
		this.con = con;
	}
	
	
	@Override
	public boolean addProject (Project project) {
		
		String query = "INSERT INTO projects (project_name,description,status,user_id,created_by) VALUES (?,?,?,?,?)";
				
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1, project.getProjectName());
			ps.setString(2, project.getDescription());
			ps.setString(3, project.getStatus());
			ps.setInt(4, project.getUserId());
			ps.setInt(5, project.getCreatedBy());
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error while adding projects: "+ e.getMessage());
		}
		return false;
	}
	
	
	@Override
	public Project getProjectById(int projectId) {
		
		String query = "SELECT * FROM projects WHERE project_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1,projectId);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				return new Project(
						rs.getInt("project_id"),
						rs.getString("project_name"),
						rs.getString("description"),
						rs.getString("status"),
						rs.getInt("user_id"),
						rs.getInt("created_by")
						);		
			}
		}
		catch(SQLException e) {
			System.out.println("Error while getting projects using projectId: " + e.getMessage());
		}
		return null;
	}
	
	
	@Override
	public List<Project> getProjectsByUserId(int userId){
		
		List<Project> list = new ArrayList<>();
		
		String query = "SELECT * FROM Projects WHERE user_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
		    ps.setInt(1, userId);
		    
		    ResultSet rs = ps.executeQuery();
		    
		    while(rs.next()) {
		    	list.add(new Project(
		    			rs.getInt("project_id"),
		    			rs.getString("project_name"),
		    			rs.getString("description"),
		    			rs.getString("status"),
		    			rs.getInt("user_id"),
		    			rs.getInt("created_by")
		    			));
		    }
		}
		catch(SQLException e) {
			System.out.println("Error while getting projects using userId: " + e.getMessage());
		}
		return list;
	}
	
	
	@Override
	public boolean updateProject(Project project) {
		
		String query = "UPDATE projects SET project_name = ?, description = ?, status = ?, created_by = ? WHERE project_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			
			ps.setString(1, project.getProjectName());
			ps.setString(2, project.getDescription());
			ps.setString(3, project.getStatus());
			ps.setInt(4, project.getCreatedBy());
			ps.setInt(5, project.getProjectId());
			
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error while updating projects: " + e.getMessage());
		}
		return false;
	}
	
	public boolean deleteProject(int projectId) {
		
		String query = "DELETE FROM projects WHERE project_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, projectId);
			
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error while deleting projects: " + e.getMessage());
		}
		return false;
	}
	
	
	@Override
	public List<Project> getAllProjects(User currentUser){
		
		List<Project> list = new ArrayList<>();
		
		try {
			String query = "";
			
			switch(currentUser.getRole()) {
			case "GLOBAL_ADMIN" :
				query = "SELECT * FROM projects;";
				break;
				
			case "ADMIN":
				query = "SELECT * FROM projects WHERE created_by = ?";
				break;
				
			case "USER":
				query =  "SELECT p.* FROM projects p " +
	                      "JOIN project_assign pa ON p.project_id = pa.project_id " +
	                      "WHERE pa.user_id = ?";
				break;
			
				default: System.out.println("Invalid role!");
				return list;
			}
			
			PreparedStatement ps = con.prepareStatement(query);
			
			if(!currentUser.getRole().equals("GLOBAL_ADMIN")) {
				ps.setInt(1, currentUser.getUserId());
			}
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Project p = new Project() ;
				p.setProjectId(rs.getInt("project_id"));
	            p.setProjectName(rs.getString("project_name"));
	            p.setDescription(rs.getString("description"));
	            p.setCreatedBy(rs.getInt("created_by"));
	            list.add(p);
			}
		}
		catch(Exception e) {
			System.out.println("Error getting all projects. " + e.getMessage());
		}
		return list;
	}
	
	@Override
	public List<Project> getProjectsCreatedBy(int adminId) {

	    List<Project> list = new ArrayList<>();

	    try{

	        String query = "SELECT * FROM projects WHERE created_by = ?";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, adminId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Project p = new Project();
	            p.setProjectId(rs.getInt("project_id"));
	            p.setProjectName(rs.getString("project_name"));
	            p.setDescription(rs.getString("description"));
	            p.setStatus(rs.getString("status"));
	            p.setCreatedBy(rs.getInt("created_by"));

	            list.add(p);
	        }

	    } 
	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	 public Project getProjectByName(String name) {
	        String sql = "SELECT project_id, project_name, description FROM projects WHERE LOWER(project_name) = LOWER(?)";
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, name);
	            try (java.sql.ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    model.Project p = new model.Project();
	                    p.setProjectId(rs.getInt("project_id"));
	                    p.setProjectName(rs.getString("project_name"));
	                    p.setDescription(rs.getString("description"));
	                    return p;
	                }
	            }
	        } catch (java.sql.SQLException e) {
	            System.out.println("Error in getProjectByName: " + e.getMessage());
	        }
	        return null;
	    }

}
