package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DAO.TaskDAO;
import model.Task;

public class TaskDAOImpl implements TaskDAO {
	
	private Connection con;
	
	public TaskDAOImpl(Connection con) {
		this.con = con;
	}

	@Override
	public boolean addTask(Task task) {
		
		String query = "INSERT INTO tasks (task_title, task_description, status, project_id, assigned_user_id) VALUES (?,?,?,?,?)";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1,task.getTaskTitle());
			ps.setString(2, task.getTaskDescription());
			ps.setString(3, task.getTaskStatus());
			ps.setInt(4, task.getProjectId());
			ps.setInt(5, task.getAssignedUserId());
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error adding task: " + e.getMessage());
		}
		return false;
	}

	@Override
	public Task getTaskById(int taskId) {
		
		String query = "SELECT * FROM tasks WHERE task_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1,taskId);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				return new Task(
				rs.getInt("task_id"),
				rs.getString("task_title"),
				rs.getString("task_description"),
				rs.getString("Status"),
				rs.getInt("project_id"),
				rs.getInt("assigned_user_id"));
			}
		}
		catch(SQLException e) {
			System.out.println("Error getting tasks by taskId: " + e.getMessage());
		}
		return null;
	}

	@Override
	public List<Task> getTasksByProjectId(int projectId) {
		
		List<Task> list = new ArrayList<>();
		
		String query = "SELECT * FROM tasks WHERE project_id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, projectId);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				list.add(new Task(
						rs.getInt("task_id"),
						rs.getString("task_title"),
						rs.getString("task_description"),
						rs.getString("status"),
						rs.getInt("project_id"),
						rs.getInt("assigned_user_id")
						));
			}
		}
		catch(SQLException e) {
			System.out.println("Error getting tasks by project: " + e.getMessage());
		}
		return list;
	}

	@Override
	public List<Task> getTasksByUserId(int userId) {
		List<Task> list = new ArrayList<>();
		
		String query = "SELECT * FROM tasks WHERE user_id = ?";
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				list.add(new Task(
						rs.getInt("task_id"),
						rs.getString("task_title"),
						rs.getString("task_description"),
						rs.getString("status"),
						rs.getInt("project_id"),
						rs.getInt("assigned_user_id")
						));
			}
		}
		catch(SQLException e) {
			System.out.println("Error getting tasks by userId: " +  e.getMessage());
		}
		return list;
	}

	@Override
	public boolean updateTask(Task task) {
		
		String query = "UPDATE tasks SET task_title = ?, task_description = ?, status = ?, project_id = ?, assigned_user_id = ? WHERE task_id = ?";
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1,task.getTaskTitle());
			ps.setString(2, task.getTaskDescription());
			ps.setString(3, task.getTaskStatus());
			ps.setInt(4, task.getProjectId());
			ps.setInt(5, task.getAssignedUserId());
			ps.setInt(6, task.getTaskId());
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error updating task: " + e.getMessage());
		}
		return false;
	}
	public Task getTaskByTitle(String title) {
	    String query = "SELECT * FROM tasks WHERE LOWER(task_title)=LOWER(?)";
	    try(PreparedStatement ps = con.prepareStatement(query)) {
	        ps.setString(1, title);
	        ResultSet rs = ps.executeQuery();
	        if(rs.next()) {
	            Task t = new Task();
	            t.setTaskId(rs.getInt("task_id"));
	            t.setTaskTitle(rs.getString("task_title"));
	            t.setProjectId(rs.getInt("project_id"));
	            t.setAssignedUserId(rs.getInt("assigned_user_id"));
	            return t;
	        }
	    } catch(SQLException e) { 
	    	System.out.println(e.getMessage()); 
	      }
	    return null;
	}

	@Override
	public boolean deleteTask(int taskId) {
		
		String query = "DELETE FROM tasks WHERE task_id = ?";
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1,taskId);
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error deleting tasks: " + e.getMessage());	
		}
		return false;
	}
	
	public List<Task> getAllTasks(){
		List<Task> tasks = new ArrayList<>();
	    String query = "SELECT * FROM tasks";
	    try (PreparedStatement ps = con.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {

	        while(rs.next()) {
	            Task t = new Task();
	            t.setTaskId(rs.getInt("task_id"));
	            t.setTaskTitle(rs.getString("task_title"));
	            t.setTaskStatus(rs.getString("status"));
	            t.setProjectId(rs.getInt("project_id"));
	            t.setAssignedUserId(rs.getInt("assigned_user_id"));
	            tasks.add(t);
	        }
	    } catch(SQLException e) {
	        System.out.println("Error getting all tasks." + e.getMessage());
	    }
	    return tasks;
	}
		
}
