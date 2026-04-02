package com.example.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.entity.User;


@Repository
public class UserDao {
	
	@Autowired
	JdbcTemplate template;

	public void saveUser(User user) {
		// TODO Auto-generated method stub
		String query = "INSERT INTO users(name,email,age) VALUES(?,?,?)";
		template.update(query,user.getName(),user.getEmail(),user.getAge());
	}
	
	public User getUser(int id) {
		String s = "select * from users where id=?";
		 List <User> list = template.query(s, (rs,rnum) -> {
			User u = new User();
			u.setId(rs.getInt("id"));
			u.setName(rs.getString("name"));
			u.setAge(rs.getInt("age"));
			u.setEmail(rs.getString("email"));
			return u;
		},id);
		 
		 return list.isEmpty() ? null: list.get(0);
	}
	
	public List<User> getAllUser() {
		String strquery = "select * from users";
		
		return template.query(strquery, (row,rownum) ->{
			User u=new User();
			u.setId(row.getInt("id"));
			 u.setName(row.getString("name"));
			 u.setAge(row.getInt("age"));
			 u.setEmail(row.getString("email"));
			 return u;
		});
	}
   
	 public void deleteUser(int id) {
	        String query = "delete from users where id=?";
	        template.update(query, id);
	    }
	    
	    public void updateUser(User user) {
	        String query = "update users set name=?, age=?, email=? where id=?";
	        
	        template.update(query,
	                user.getName(),
	                user.getAge(),
	                user.getEmail(),
	                user.getId());
	    }
}
