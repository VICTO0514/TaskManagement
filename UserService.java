package service;

import java.util.List;
import model.User;

public interface UserService {
	
	void createUser(User requester, User user);
	User findUser(User requester,int userId);
	List<User> listAllUsers(User requester);
	void updateUsers(User requester, User user);
	void deleteUsers(User requester, int id);
	List<User> getUserCreatedBy(User requester);
	User login(String email, String pass);
	User findByEmail(User requester, String email);
	
}
