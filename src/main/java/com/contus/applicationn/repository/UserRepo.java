package com.contus.applicationn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.contus.applicationn.model.User;





public interface UserRepo extends JpaRepository<User,Long>{

	@Query("select c from User c where c.email= :email ")
	Optional<User> findByEmail(@Param("email") String  email);

}
