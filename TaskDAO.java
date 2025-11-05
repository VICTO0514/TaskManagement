package DAO;

import java.util.List;

import model.Task;

public interface TaskDAO {
	
	boolean addTask(Task task);
	Task getTaskById(int taskId);
	List<Task> getTasksByProjectId(int projectId);
	List<Task> getTasksByUserId(int userId);
	boolean updateTask(Task task);
	public Task getTaskByTitle(String title);
	boolean deleteTask(int taskId);
	List<Task> getAllTasks();
}

