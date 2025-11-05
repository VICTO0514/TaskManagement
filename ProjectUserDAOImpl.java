package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DAO.ProjectUserDAO;
import model.ProjectUser;

public class ProjectUserDAOImpl implements ProjectUserDAO {
	
	private Connection con;
	
	public ProjectUserDAOImpl(Connection con) {
		this.con = con;
	}

	@Override
	public boolean assignUserToProject(ProjectUser projectUser) {
		
		 String checkquery = "SELECT 1 FROM project_users WHERE project_id = ? AND user_id = ?";
		    try(PreparedStatement check = con.prepareStatement(checkquery)) {

		        check.setInt(1, projectUser.getProjectId());
		        check.setInt(2, projectUser.getUserId());

		        ResultSet rs = check.executeQuery();
		        if(rs.next()) {
		            System.out.println("User already assigned to this project!");
		            return false;
		        }
		    } catch(SQLException e) {
		        System.out.println("Error checking project assign: " + e.getMessage());
		        return false;
		    }
		    String query = "INSERT INTO project_users (project_id, user_id, role_in_project) VALUES (?,?,?)";
		    try(PreparedStatement ps = con.prepareStatement(query)){
			    ps.setInt(1, projectUser.getProjectId());
			    ps.setInt(2, projectUser.getUserId());
			    ps.setString(3, projectUser.getRoleInProject());
			    return ps.executeUpdate() > 0;
		    }
		    catch(SQLException e) {
			    System.out.println("Error assigning project to user: " + e.getMessage());
		    }
		    return false;
	}

	
	@Override
	public List<ProjectUser> getUsersByProject(int projectId) {
		
		List<ProjectUser> list = new ArrayList<>();
		
		String query = "SELECT * FROM project_users WHERE project_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, projectId);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				list.add(new ProjectUser(
						rs.getInt("projectUser_id"),
						rs.getInt("project_id"),
						rs.getInt("user_id"),
						rs.getString("role_in_project"),
						rs.getTimestamp("assigned_at").toLocalDateTime()));			
			}
		}
		catch(SQLException e) {
			System.out.println("Error while getting users  by project: " + e.getMessage());
		}
		return list;
	}

	
	@Override
	public List<ProjectUser> getProjectByUsers(int userId) {
		
		List<ProjectUser> list = new ArrayList<>();
		
		String query = "SELECT * FROM project_users WHERE user_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1,userId);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				list.add(new ProjectUser(
						rs.getInt("projectUser_id"),
						rs.getInt("project_id"),
						rs.getInt("user_id"),
						rs.getString("role_in_project"),
						rs.getTimestamp("assigned_at").toLocalDateTime()));
			}
		}
		catch(SQLException e) {
			System.out.println("Error getting projects by users: " + e.getMessage());
		}
		return list;
	}

	
	@Override
	public boolean updateUserRoleinProject(int projectId, int userId, String roleInProject) {
		
		String query = "UPDATE project_users SET role_in project = ? WHERE project_id = ? AND user_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1, roleInProject);
			ps.setInt(2, projectId);
			ps.setInt(3, userId);
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error updating users role in project: " + e.getMessage());
		}
		return false;
	}

	@Override
	public boolean deleteUserFromProject(int projectId, int userId) {
		
		String query = "DELETE FROM project_users WHERE project_id = ? AND user_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, projectId);
			ps.setInt(2, userId);
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error removing user from project: " + e.getMessage());
		}
		return false;
	}
	
	
	
}
