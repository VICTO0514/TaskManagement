package DAO;

import model.User;
import java.util.List;

public interface UserDAO {
	
	boolean addUser(User user);
	User getUserById(int userId);
	boolean updateUser(User user);
	boolean deleteUser(int id);
	List<User> getAllUsers();
	List<User> getUserCreatedBy(int adminId);
	User getUserByEmail(String email);

}
