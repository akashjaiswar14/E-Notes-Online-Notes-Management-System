package com.my_webApp.project.ebook.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.my_webApp.project.ebook.connection.JdbcConnection;
import com.my_webApp.project.ebook.dto.Post;

public class PostDao {

	public boolean addNotes(String title, String content, int uid) {
		try(Connection connection = JdbcConnection.getConnectionToDB();){
			String insertPost = "insert into post(post_title, post_content,user_id) values(?,?,?)";
			PreparedStatement pstm = connection.prepareStatement(insertPost);
			pstm.setString(1, title);
			pstm.setString(2, content);
			pstm.setInt(3, uid);
			int row = pstm.executeUpdate();
			if(row>0) {
				return true;
			}
			else {
				return false;
			}
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public List<Post> getAllPost(int uid){
		List<Post> postList = new ArrayList<Post>();
		
		try(Connection connection = JdbcConnection.getConnectionToDB();){
			String getPost = "select * from post where user_id = ? order by id DESC";
			PreparedStatement pstm = connection.prepareStatement(getPost);
			pstm.setInt(1, uid);
			ResultSet rst = pstm.executeQuery();
			while(rst.next()) {
				String postTitle = rst.getString("post_title");
				String postContent = rst.getString("post_content");
				Date date = rst.getDate("date");
				int postId = rst.getInt("id");
				
				Post post = new Post();
				post.setContent(postContent);
				post.setId(postId);
				post.setPdate(date);
				post.setTitle(postTitle);
				
				postList.add(post);
			}
			if(postList.isEmpty()) {
				System.out.println("check");
			}
			else {
				System.out.println("checkkkk");
			}
			return postList;
			
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public Post getPostById(int noteId) {
		Post post = null;
		try(Connection connection = JdbcConnection.getConnectionToDB();){
			String query = "select * from post where id = ?";
			PreparedStatement pstm = connection.prepareStatement(query);
			pstm.setInt(1, noteId);
			ResultSet rst = pstm.executeQuery();
			if(rst.next()) {
				post = new Post();
				post.setContent(rst.getString("post_content"));
				post.setPdate(rst.getDate("date"));
				post.setTitle(rst.getString("post_title"));
				post.setId(rst.getInt("id"));
			}
			return post;
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public boolean updateNode(int noteId, String title, String content) {
		try(Connection connection = JdbcConnection.getConnectionToDB();){
			String updateQuery = "update post set post_title=?, post_content=? where id = ?";
			PreparedStatement pstm = connection.prepareStatement(updateQuery);
			pstm.setString(1, title);
			pstm.setString(2, content);
			pstm.setInt(3, noteId);
			int i = pstm.executeUpdate();
			if(i==1) {
				return true;
			}else {
				return false;
			}
					
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean deletePostById(int noteId) {
		try(Connection connection = JdbcConnection.getConnectionToDB();) {
			String deleteQuery = "delete from post where id = ?";
			PreparedStatement pstm = connection.prepareStatement(deleteQuery);
			pstm.setInt(1, noteId);
			int n = pstm.executeUpdate();
			if(n>0) {
				return true;
			}
			else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
