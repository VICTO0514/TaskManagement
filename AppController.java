package controller;

import java.util.List;
import model.Project;
import model.Task;
import model.User;
import model.ProjectUser;
import service.ProjectService;
import service.UserService;
import service.TaskService;
import service.ProjectUserService;
import view.ConsoleView;

public class AppController {

    private UserService userService;
    private ProjectService projectService;
    private TaskService taskService;
    private ProjectUserService projectUserService;

    private ConsoleView view = new ConsoleView();
    private User currentUser;

    public AppController(UserService us, ProjectService ps, TaskService ts, ProjectUserService pus) {
        this.userService = us;
        this.projectService = ps;
        this.taskService = ts;
        this.projectUserService = pus;
    }

    // ======== App Entry ========
    public void startApp() {
        initializeGlobalAdmin();
        loginUser();
    }

    private void initializeGlobalAdmin() {
        List<User> users = userService.listAllUsers(null); // null for system-wide
        if (users == null || users.isEmpty()) {
            view.printLine("No users found! Create a Global Admin first.");
            String name = view.readLine("Name: ");
            String email = view.readLine("Email: ");
            String pass = view.readLine("Password: ");

            User admin = new User();
            admin.setName(name);
            admin.setEmail(email);
            admin.setPassword(pass);
            admin.setRole("ADMIN");

            userService.createUser(null, admin);
            view.printLine("Global Admin created successfully!\n");
        }
    }

    // ======== Login ========
    private void loginUser() {
        while (true) {
            view.printLine("\n---- LOGIN ----");
            String email = view.readLine("Email: ");
            String pass = view.readLine("Password: ");
            currentUser = userService.login(email, pass);

            if (currentUser == null) {
                view.printLine("Invalid Credentials.");
            } else {
                view.printLine("Welcome: " + currentUser.getName() + " (" + currentUser.getRole() + ")");
                mainMenu();
                break;
            }
        }
    }

    // ======== Main Menu ========
    private void mainMenu() {
        while (true) {
            view.printLine("\n---- MENU ----");
            view.printLine("1. CREATE USER");
            view.printLine("2. CREATE PROJECT");
            view.printLine("3. ASSIGN USER TO PROJECT");
            view.printLine("4. LIST USERS BY PROJECT");
            view.printLine("5. LIST PROJECTS BY USER");
            view.printLine("6. CREATE TASK");
            view.printLine("7. UPDATE TASK");
            view.printLine("8. DELETE TASK");
            view.printLine("9. LIST TASKS BY PROJECT");
            view.printLine("10. LIST TASKS BY USER");
            view.printLine("11. REMOVE USER FROM PROJECT");
            view.printLine("0. EXIT");

            int option;
            try { option = Integer.parseInt(view.readLine("Enter Option: ")); }
            catch (NumberFormatException e) { view.printLine("Invalid input."); continue; }

            switch(option) {
                case 1: createUser(); break;
                case 2: createProject(); break;
                case 3: assignUserToProject(); break;
                case 4: listUsersByProject(); break;
                case 5: listProjectsByUser(); break;
                case 6: createTask(); break;
                case 7: updateTask(); break;
                case 8: deleteTask(); break;
                case 9: listTasksByProject(); break;
                case 10: listTasksByUser(); break;
                case 11: deleteProject(); break;
                case 0: return;
                default: view.printLine("Invalid Option!"); break;
            }
        }
    }

    // ======== User Operations ========
    private void createUser() {
        String name = view.readLine("Name: ");
        String email = view.readLine("Email: ");
        String pass = view.readLine("Password: ");
        String role = view.readLine("Role (ADMIN/USER): ");

        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(pass);
        u.setRole(role);

        userService.createUser(currentUser, u);
        view.printLine("User created successfully!");
    }

    // ======== Project Operations ========
    private void createProject() {
        String name = view.readLine("Project Name: ");
        String desc = view.readLine("Description: ");
        String status = view.readLine("Status: ");

        int ownerId = currentUser.getUserId();
        Project p = new Project();
        p.setProjectName(name);
        p.setDescription(desc);
        p.setStatus(status);
        p.setCreatedBy(currentUser.getUserId());
        p.setUserId(ownerId);

        projectService.addProject(p);
        view.printLine("Project created successfully!");
    }

    private void assignUserToProject() {
        List<Project> projects = projectService.listAllProjects(currentUser);
        if (projects.isEmpty()) { view.printLine("No projects available."); return; }

        view.printLine("Select Project:");
        view.printProjects(projects);
        int projChoice = Integer.parseInt(view.readLine("Choice: ")) - 1;
        if (projChoice < 0 || projChoice >= projects.size()) { view.printLine("Invalid project."); return; }

        List<User> users = userService.listAllUsers(currentUser);
        view.printLine("Select User:");
        view.printUsers(users);
        int userChoice = Integer.parseInt(view.readLine("Choice: ")) - 1;
        if (userChoice < 0 || userChoice >= users.size()) { view.printLine("Invalid user."); return; }

        String roleInProj = view.readLine("Role in project (PROJECT_ADMIN/MEMBER): ").toUpperCase();

        ProjectUser pu = new ProjectUser();
        pu.setProjectId(projects.get(projChoice).getProjectId());
        pu.setUserId(users.get(userChoice).getUserId());
        pu.setRoleInProject(roleInProj);

        projectUserService.assignUserToProject(currentUser, pu);
        view.printLine("User assigned to project successfully!");
    }

    private void listUsersByProject() {
        List<Project> projects = projectService.listAllProjects(currentUser);
        if (projects.isEmpty()) { view.printLine("No projects available."); return; }

        view.printLine("Select Project:");
        view.printProjects(projects);
        int projChoice = Integer.parseInt(view.readLine("Choice: ")) - 1;
        if (projChoice < 0 || projChoice >= projects.size()) { view.printLine("Invalid project."); return; }

        List<ProjectUser> assigned = projectUserService.getUsersByProject(projects.get(projChoice).getProjectId());
        List<User> allUsers = userService.listAllUsers(currentUser);

        view.printProjectUsers(assigned, allUsers);
    }

    private void listProjectsByUser() {
        List<User> users = userService.listAllUsers(currentUser);
        view.printLine("Select User:");
        view.printUsers(users);
        int userChoice = Integer.parseInt(view.readLine("Choice: ")) - 1;
        if (userChoice < 0 || userChoice >= users.size()) { view.printLine("Invalid user."); return; }

        User selected = users.get(userChoice);
        List<Project> projects = projectService.getProjectsByUser(selected.getUserId());
        view.printProjects(projects);
    }

    // ======== Task Operations ========
    private void createTask() {
        List<Project> projects = projectService.listAllProjects(currentUser);
        if (projects.isEmpty()) { view.printLine("No projects available."); return; }

        view.printLine("Select Project:");
        view.printProjects(projects);
        int projChoice = Integer.parseInt(view.readLine("Choice: ")) - 1;
        if (projChoice < 0 || projChoice >= projects.size()) { view.printLine("Invalid project."); return; }

        Project project = projects.get(projChoice);
        List<User> assignees = projectUserService.getUsersInProject(project.getProjectId());
        view.printLine("Select Assignee:");
        view.printUsers(assignees);
        int userChoice = Integer.parseInt(view.readLine("Choice: ")) - 1;
        if (userChoice < 0 || userChoice >= assignees.size()) { view.printLine("Invalid user."); return; }

        String title = view.readLine("Task Title: ");
        String desc = view.readLine("Description: ");
        String status = view.readLine("Status (TODO/IN_PROGRESS/DONE): ");

        Task t = new Task();
        t.setTaskTitle(title);
        t.setTaskDescription(desc);
        t.setTaskStatus(status);
        t.setProjectId(project.getProjectId());
        t.setAssignedUserId(assignees.get(userChoice).getUserId());

        taskService.createTask(currentUser, t);
        view.printLine("Task created successfully!");
    }

    private void updateTask() {
        List<Task> tasks = taskService.listTasksByUser(currentUser);
        if (tasks.isEmpty()) { view.printLine("No tasks available."); return; }
        view.printTasks(tasks);

        int taskChoice = Integer.parseInt(view.readLine("Select Task: ")) - 1;
        if (taskChoice < 0 || taskChoice >= tasks.size()) { view.printLine("Invalid task."); return; }

        Task selected = tasks.get(taskChoice);
        String status = view.readLine("New Status (TODO/IN_PROGRESS/DONE): ");
        taskService.updateTask(currentUser, selected.getTaskId(), status, null);

        view.printLine("Task updated successfully!");
    }

    private void deleteTask() {
        List<Task> tasks = taskService.listTasksByUser(currentUser);
        if (tasks.isEmpty()) { view.printLine("No tasks available."); return; }
        view.printTasks(tasks);

        int taskChoice = Integer.parseInt(view.readLine("Select Task to delete: ")) - 1;
        if (taskChoice < 0 || taskChoice >= tasks.size()) { view.printLine("Invalid task."); return; }

        taskService.deleteTask(currentUser, tasks.get(taskChoice).getTaskId());
        view.printLine("Task deleted successfully!");
    }

    private void listTasksByProject() {
        List<Project> projects = projectService.listAllProjects(currentUser);
        if (projects.isEmpty()) { view.printLine("No projects available."); return; }
        view.printProjects(projects);

        int projChoice = Integer.parseInt(view.readLine("Select Project: ")) - 1;
        if (projChoice < 0 || projChoice >= projects.size()) { view.printLine("Invalid project."); return; }

        List<Task> tasks = taskService.listTasksByProject(currentUser, projects.get(projChoice).getProjectId());
        view.printTasks(tasks);
    }

    private void listTasksByUser() {
        List<Task> tasks = taskService.listTasksByUser(currentUser);
        if (tasks.isEmpty()) { view.printLine("No tasks available."); return; }
        view.printTasks(tasks);
    }

    // ======== Remove User from Project ========
    private void deleteProject() {
        String projName = view.readLine("Project Name: ");
        Project p = projectService.findByName(projName); // Service handles DAO
        if (p == null) { view.printLine("Project not found!"); return; }

        String email = view.readLine("User Email to remove: ");
        User u = userService.findByEmail(email); // Service handles DAO
        if (u == null) { view.printLine("User not found!"); return; }

        projectUserService.removeUser(u, p.getProjectId(), u.getUserId());
        view.printLine("User removed from project successfully!");
    }
}
