package serviceImpl;

import java.util.ArrayList;
import java.util.List;

import DAO.TaskDAO;
import model.Task;
import model.User;
import service.TaskService;
import service.UserService;

public class TaskServiceImpl implements TaskService {
	
	private TaskDAO taskDao;
	private UserService userService;

	public TaskServiceImpl(TaskDAO taskDAO,UserService userService) {
		this.taskDao = taskDAO;
		this.userService =userService;
	}


	@Override
	public void createTask(User requester, Task task) {

		if(!"ADMIN".equalsIgnoreCase(requester.getRole())) {
			System.out.println("Access denied. Only ADMIN can create tasks.");
			return;
		}
		
		if(task.getTaskTitle() == null || task.getTaskTitle().isEmpty()) {
			System.out.println("Task title required.");
			return;
		}
		
		boolean created = taskDao.addTask(task);
		System.out.println(created ? "Task created successfully!" : "Failed to create task");
	}

	@Override
	public void updateTask(User requester,int taskId, String newStatus, Integer newAssigneeId) {
	    Task task = taskDao.getTaskById(taskId);
	    if (task == null) {
	        System.out.println("Task not found!");
	        return;
	    }
		if(!"ADMIN".equalsIgnoreCase(requester.getRole()) && requester.getUserId() != task.getAssignedUserId()){
			System.out.println("Access denied. You cannot update this task.");
			return;
		}
	    if (newStatus == null || (!newStatus.equalsIgnoreCase("TODO")
	            && !newStatus.equalsIgnoreCase("IN_PROGRESS")
	            && !newStatus.equalsIgnoreCase("DONE"))) {
	        System.out.println("Invalid status value.");
	        return;
	    }
	    if (newAssigneeId != null) {
	        User assignee = userService.findUser(requester, newAssigneeId);
	        if (assignee == null) {
	            System.out.println("Assignee not found. Keeping current assignee.");
	        } else {
	            task.setAssignedUserId(newAssigneeId);
	        }
	    }
	    task.setTaskStatus(newStatus);
		boolean updated = taskDao.updateTask(task);
		System.out.println(updated ? "Task Updated successfully!" : "Failed to update task.");
		
	}

	@Override
	public void deleteTask(User requester, int taskId) {
		
		if(!"ADMIN".equalsIgnoreCase(requester.getRole())) {
			System.out.println("Access denied. Only ADMIN can delete task.");
			return;
		}
		Task existingTask = taskDao.getTaskById(taskId);
		    if (existingTask == null) {
		        System.out.println("Task not found!");
		        return;
		}
		boolean deleted = taskDao.deleteTask(taskId);
		System.out.println(deleted ? "Deleted successfully." : "Failed to delete.");
	}

	@Override
	public List<Task> listTasksByProject(User requester, int projectId) {
		 List<Task> allTasks = taskDao.getTasksByProjectId(projectId);
		    List<Task> filteredTasks = new ArrayList<>();

		    for (Task task : allTasks) {
		        if (requester.getIsGlobalAdmin()) {
		            filteredTasks.add(task); 
		        } 
		        else if ("ADMIN".equalsIgnoreCase(requester.getRole())) {
		            User assignedUser = userService.findUser(requester, task.getAssignedUserId());
		            if (assignedUser != null) filteredTasks.add(task);
		        } 
		        else { 
		            if (task.getAssignedUserId() == requester.getUserId()) filteredTasks.add(task); 
		        }
		    }
		    if (filteredTasks.isEmpty()) {
		        System.out.println("No tasks found for this project.");
		    } else {
		        filteredTasks.forEach(System.out::println);
		    }

		    return filteredTasks;
		}

	@Override
	public List<Task> listTasksByUser(User requester) {
		List<Task> allTasks = taskDao.getAllTasks();
	    List<Task> filteredTasks = new ArrayList<>();
	    if (requester.getIsGlobalAdmin()) {
	        filteredTasks.addAll(allTasks);
	    } 
	    else if ("ADMIN".equalsIgnoreCase(requester.getRole())) {
	        for (Task task : allTasks) {
	            User assignedUser = userService.findUser(requester, task.getAssignedUserId());
	            if (assignedUser != null) filteredTasks.add(task);
	        }
	    } 
	    else { 
	    	for (Task task : allTasks) {
	            if (task.getAssignedUserId() == requester.getUserId()) filteredTasks.add(task);
	        }
	    }
	    if (filteredTasks.isEmpty()) {
	        System.out.println("No tasks available.");
	    } else {
	        System.out.println("\nTasks visible to " + requester.getName() + ":");
	        filteredTasks.forEach(System.out::println);
	    }
	    return filteredTasks;        		  
	}
	
	@Override
	public Task getTaskByTitle(User requester, String title) {
	    Task task = taskDao.getTaskByTitle(title);
	    if(task == null) {
	    	return null;
	    }
	    if(requester.getIsGlobalAdmin()) {
	    	return task;
	    }
	    if("USER".equalsIgnoreCase(requester.getRole())) {
	    	if(task.getAssignedUserId() != requester.getUserId()) {
	    		return null;
	    	}
	    }
	    if("ADMIN".equalsIgnoreCase(requester.getRole())){
	    	User assignedUser = userService.findUser(requester,task.getAssignedUserId());
	    	if(assignedUser == null) {
	    		return null;
	    	}
	    }
	    return task;
	}
	
}
