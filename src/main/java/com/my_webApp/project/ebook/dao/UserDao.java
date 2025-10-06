package com.my_webApp.project.ebook.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


import com.my_webApp.project.ebook.connection.JdbcConnection;
import com.my_webApp.project.ebook.dto.User;

public class UserDao {
	
	public int insertUserDetails(User user) {
		try(Connection connection = JdbcConnection.getConnectionToDB();){
			String insertUser = "insert into user(name,email,password) values(?,?,?)";
			PreparedStatement pstm = connection.prepareStatement(insertUser);
			pstm.setString(1, user.getUserName());
			pstm.setString(2, user.getUserEmail());
			pstm.setString(3, user.getUserPassword());
			return pstm.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	public List<User> showUserByEmail(String email) {
		List<User> userList = new ArrayList<User>();
		try(Connection connection = JdbcConnection.getConnectionToDB();){
			String showUser = "select * from user where email = ?";
			PreparedStatement pstm = connection.prepareStatement(showUser);
			pstm.setString(1, email);
			ResultSet rst = pstm.executeQuery();
			while(rst.next()) {
				String name = rst.getString("name");
				String password = rst.getString("password");
				String userEmail = rst.getString("email");
				int id = rst.getInt("id");
				
				User user = new User(name,email,password);
				user.setUserEmail(userEmail);
				user.setId(id);
				userList.add(user);
			}
			return userList;
			
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
		
}
