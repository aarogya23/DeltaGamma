package com.DeltaGamma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DeltaGamma.Model.UserClass;

public interface UserRepository extends JpaRepository<UserClass, Integer> {
	
	boolean existsByUsernameAndPassword(String username, String password);

}
