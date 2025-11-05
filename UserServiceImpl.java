package serviceImpl;

import java.util.Collections;
import java.util.List;

import DAO.UserDAO;
import model.User;
import service.UserService;

public class UserServiceImpl implements UserService {
	
	private UserDAO userDao;
	
	public UserServiceImpl(UserDAO userDao) {
		this.userDao = userDao;
	}
	
	@Override
	public User login(String email, String password) {
		  User user = userDao.getUserByEmail(email);

		    if(user == null) {
		        System.out.println("Email Invalid!");
		        return null;
		    }
		    if(!user.getPassword().equals(password)) {
		        System.out.println("Invalid password!");
		        return null;
		    }
		    System.out.println("Login successful!");
		    return user;
	}

	@Override
	public void createUser(User requester, User user) {

		   if(requester == null) {
		        List<User> users = userDao.getAllUsers();
		        if(users.isEmpty()) {
		            user.setCreatedBy(0); 
		            userDao.addUser(user);
		            System.out.println("Global Admin created successfully!");
		            return;
		        } else {
		            System.out.println("Invalid request!");
		            return;
		        }
		    }
		
	    if(!(requester.getIsGlobalAdmin() || requester.getRole().equalsIgnoreCase("ADMIN"))) {
	        System.out.println("ACCESS DENIED : Only Admin / Global Admin can create users");
	        return;
	    }
		
		if(user.getName() == null || user.getName().isEmpty()) {
			System.out.println("Name required.");
			return;
		}
		
		if (user.getEmail() == null || !user.getEmail().contains("@")) {
            System.out.println("Invalid email format!");
            return;
        }
		
		if(!(user.getRole().equalsIgnoreCase("USER") || user.getRole().equalsIgnoreCase("ADMIN"))) {
		    System.out.println("Invalid role! role must be USER / ADMIN");
		    return;
		}
		
		user.setCreatedBy(requester.getUserId());
		
		boolean added = userDao.addUser(user);
		if(added) {
			System.out.println("User successfully Created!");
		}
		else {
			System.out.println("Failed to create user.");
		}
	}


	@Override
	public List<User> listAllUsers(User requester) {
		
		if(requester == null) {
			System.out.println("Login required!");
	        return null;
		}
		if(requester.getIsGlobalAdmin()) {
			return userDao.getAllUsers();
		}
		else if("ADMIN".equalsIgnoreCase(requester.getRole())){
			return userDao.getUserCreatedBy(requester.getUserId());
		}
		return Collections.singletonList(requester); 	
	}
	
	
	@Override
	public User findUser(User requester, int userId) {

	    User target = userDao.getUserById(userId);
	    if(target == null){
	        System.out.println("User not found");
	        return null;
	    }
	    if(requester.getIsGlobalAdmin()){
	        return target;
	    }	
	    if("ADMIN".equalsIgnoreCase(requester.getRole()) && target.getCreatedBy() == requester.getUserId()){
	        return target;
	    }
	    if(requester.getUserId() == userId){
	        return target;
	    }
	    System.out.println("Access denied!");
	    return null;	
	}


	@Override
	public void updateUsers(User requester, User user) {
		if(!"ADMIN".equalsIgnoreCase(requester.getRole()) || requester.getUserId() == user.getUserId()){
			userDao.updateUser(user);
			System.out.println("User updated successfully!");
		}
		else {
			System.out.println("Access denied: only ADMIN can create users!");
		}
	}

	@Override
	public void deleteUsers(User requester, int userId) {
		if(!"ADMIN".equalsIgnoreCase(requester.getRole())) {
			System.out.println("Access denied: only ADMIN can create users!");
			return;
		}
		userDao.deleteUser(userId);
		System.out.println("User deleted successfully!");
	}

	@Override
	public List<User> getUserCreatedBy(User requester) {
		
		if(!"ADMIN".equalsIgnoreCase(requester.getRole())) {
			System.out.println("Access denied. Only ADMIN can view their USERS!");
			return null;
		}
		return userDao.getUserCreatedBy(requester.getUserId());
	}
	
	@Override
	public User findByEmail(User requester, String email) {

	    User target = userDao.getUserByEmail(email);

	    if(target == null){
	        System.out.println("User not found");
	        return null;
	    }
	    if(requester.getIsGlobalAdmin()){
	        return target;
	    }
	    if("ADMIN".equalsIgnoreCase(requester.getRole()) && target.getCreatedBy() == requester.getUserId()){
	        return target;
	    }
	    if(requester.getUserId() == target.getUserId()){
	        return target;
	    }
	    System.out.println("Access denied!");
	    return null;
	}



}
