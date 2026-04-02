package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.User;
import com.example.service.UserService;

@RestController
public class UserController {
   @Autowired
   UserService service;

   @PostMapping("/save")
   public ResponseEntity<String> createUser(@RequestBody User user){
	   service.addUser(user);
	   return ResponseEntity.ok("User created successfully");
   }
   
   @GetMapping("/get/{id}")
   public ResponseEntity<User> getuser(@PathVariable int id){
	   User u = service.getUser(id);
	   return ResponseEntity.ok(u);
   }
   
   @GetMapping("/getAll")
	public ResponseEntity<List<User>> getAll(){
		List<User> u=service.getAllUsers();
		
		return ResponseEntity.ok(u);
	}
   
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<?> deleteUser(@PathVariable int id) {
       service.deleteUser(id);
       return ResponseEntity.status(204).build();
   }
   
   @PutMapping("/update/{id}")
   public ResponseEntity<String> updateUser(@PathVariable int id, @RequestBody User user) {
       user.setId(id);
       service.updateUser(user);
       return ResponseEntity.ok("User updated successfully");
   }
   
}
