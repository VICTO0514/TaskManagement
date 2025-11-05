package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import DAO.UserDAO;
import model.User;

public class UserDAOImpl implements UserDAO {
	
	private Connection con;
	
	public UserDAOImpl(Connection con) {
		this.con = con;
	}
	
	@Override
	public boolean addUser(User user) {
		
		String query = "INSERT INTO users (name,email,password,role,created_by,is_global_admin) VALUES (?,?,?,?,?,?)";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			ps.setInt(5, user.getCreatedBy());
			ps.setBoolean(6, user.getIsGlobalAdmin());
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error while adding user: " + e.getMessage());
		}
		return false;
	}
	
	@Override
	public User getUserById(int id){
		
		String query = "SELECT * FROM users WHERE id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				return new User(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getString("email"),
						rs.getString("password"),
						rs.getString("role"),
						rs.getTimestamp("created_at").toLocalDateTime(),
						rs.getInt("created_by")
						);
			}
		}
		catch(SQLException e) {
			System.out.println("Error while getting details: " + e.getMessage());
		}
		return null;
	}
	
	
	@Override
	public boolean updateUser(User user) {
		
		String query = "UPDATE users SET name = ?, email = ?, password = ?, role = ? WHERE id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			ps.setInt(5, user.getUserId());
			
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error while updating user: "+e.getMessage());
		}
		return false;
	}
	
	@Override
	public boolean deleteUser(int id) {
		
		String query = "DELETE FROM users WHERE id = ?";
		
		try(PreparedStatement ps = con.prepareStatement(query)){
			ps.setInt(1, id);
			
			return ps.executeUpdate() > 0;
		}
		catch(SQLException e) {
			System.out.println("Error while deleting user: "+ e.getMessage());
		}
		return false;
	}
	
	@Override
	public List<User> getAllUsers(){
		List<User> users = new ArrayList<>();		
		String query = "SELECT * FROM users";
		try(Statement s = con.createStatement()){
			ResultSet rs = s.executeQuery(query);	
			while(rs.next()) {
				User u = new User(
					rs.getInt("id"),
					rs.getString("name"),
					rs.getString("email"),
					rs.getString("password"),
					rs.getString("role"),
					rs.getTimestamp("created_at")== null ? null : rs.getTimestamp("created_at").toLocalDateTime(),
					rs.getInt("created_by")
					);
				u.setGlobalAdmin(rs.getBoolean("is_global_admin"));
	            users.add(u);
		   }
		}
		catch(SQLException e) {
			System.out.println("Error while getting user Details: "+e.getMessage());
		}
		return users;
	}
	
	@Override
	public List<User> getUserCreatedBy(int adminId){
	    List<User> users = new ArrayList<>();
	    String query = "SELECT * FROM users WHERE created_by = ?";
	    
	    try(PreparedStatement ps = con.prepareStatement(query)){
	        ps.setInt(1, adminId);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()) {
	            users.add(new User(
	                rs.getInt("id"),
	                rs.getString("name"),
	                rs.getString("email"),
	                rs.getString("password"),
	                rs.getString("role"),
	                rs.getTimestamp("created_at").toLocalDateTime()
	            ));
	        }
	    } catch(SQLException e) {
	        System.out.println("Error while getting users by admin: " + e.getMessage());
	    }
	    return users;
	}
	
    public int getUserIdByEmail(String email){
        try(PreparedStatement ps=con.prepareStatement("SELECT id FROM users WHERE email=?")){
            ps.setString(1,email);
            var rs=ps.executeQuery();
            if(rs.next()) {
            return rs.getInt(1);
            }
        }
        catch(Exception e){e.printStackTrace();}
        return -1;
    }
	
	@Override
	public User getUserByEmail(String email) {

	    String query = "SELECT * FROM users WHERE email = ?";
	    try(PreparedStatement ps = con.prepareStatement(query)){
	        ps.setString(1, email);
	        ResultSet rs = ps.executeQuery();
	        if(rs.next()) {
	            User u = new User(
	                rs.getInt("id"),
	                rs.getString("name"),
	                rs.getString("email"),
	                rs.getString("password"),
	                rs.getString("role"),
	                rs.getTimestamp("created_at") == null ? null : rs.getTimestamp("created_at").toLocalDateTime(),
	                rs.getInt("created_by")
	            );
	            u.setGlobalAdmin(rs.getBoolean("is_global_admin"));
	            return u;
	        }
	    } catch(SQLException e) {
	        System.out.println("Error fetching user by email : "+ e.getMessage());
	    }
	    return null;
	}
	
}
