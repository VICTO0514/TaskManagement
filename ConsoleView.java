package view;

import java.util.List;
import java.util.Scanner;
import model.Project;
import model.Task;
import model.User;
import model.ProjectUser;

public class ConsoleView {
    private Scanner sc = new Scanner(System.in);

    public String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    public void printLine(String message) {
        System.out.println(message);
    }

    public void printProjects(List<Project> projects) {
        for (int i = 0; i < projects.size(); i++) {
            System.out.println((i + 1) + ". " + projects.get(i).getProjectName());
        }
    }

    public void printUsers(List<User> users) {
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i).getName() + " (" + users.get(i).getEmail() + ")");
        }
    }

    public void printTasks(List<Task> tasks) {
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            System.out.println((i + 1) + ". " + t.getTaskTitle() + " (Status: " + t.getTaskStatus() + ")");
        }
    }

    public void printProjectUsers(List<ProjectUser> projectUsers, List<User> allUsers) {
        for (ProjectUser pu : projectUsers) {
            for (User u : allUsers) {
                if (u.getUserId() == pu.getUserId()) {
                    System.out.println("-- " + u.getName() + " (" + u.getEmail() + ") - Role: " + pu.getRoleInProject());
                }
            }
        }
    }
}
