package com.deloitte.its.user.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.deloitte.its.user.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer>
{
	Optional<User> findByEmail(String email);
	Optional<User> findByName(String name);
	
	boolean existsByEmail(String email);
	
}