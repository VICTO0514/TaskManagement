package DAOFactor;

import java.sql.Connection;

import DAO.ProjectDAO;
import DAO.ProjectUserDAO;
import DAO.TaskDAO;
import DAO.UserDAO;
import app.DBConnection;
import dao.impl.ProjectDAOImpl;
import dao.impl.UserDAOImpl;
import dao.impl.ProjectUserDAOImpl;
import dao.impl.TaskDAOImpl;

public class DAOFactory {
	
	private static Connection con;
	
	static {
		try {
			con = DBConnection.getConnection();
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public static UserDAO getUserDAO() {
		return new UserDAOImpl(con);
	}
	
	public static ProjectDAO getProjectDAO() {
		return new ProjectDAOImpl(con);
	}
	
	public static ProjectUserDAO getProjectUserDAO() {
		return new ProjectUserDAOImpl(con);
	}
	
	public static TaskDAO getTaskDAO() {
		return new TaskDAOImpl(con);
	}
	
	
}
