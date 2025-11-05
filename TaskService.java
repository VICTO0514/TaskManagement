package service;

import java.util.List;

import model.Task;
import model.User;

public interface TaskService {
	
	void createTask(User requester, Task task);
	void updateTask(User requester, int taskId, String newStatus, Integer newAssigneeId);
	void deleteTask(User requester, int taskId);
	List<Task> listTasksByProject(User requester, int projectId);
	Task getTaskByTitle(User requester,String title);
	List<Task> listTasksByUser(User requester);
	
}
