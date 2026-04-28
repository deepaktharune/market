package com.contus.applicationn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.contus.applicationn.model.User;

import com.contus.applicationn.repository.UserRepo;
@Service
public class UserService {
	@Autowired
	private UserRepo repo;
	
public User createuser(User user) {
	repo.save(user);
	return user;
}
public User getuserbyid(Long id) {
	return repo.getReferenceById(id);
}


}
