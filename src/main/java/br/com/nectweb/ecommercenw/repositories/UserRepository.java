package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.UserDetails;

import br.com.nectweb.ecommercenw.entities.User;

public interface UserRepository extends JpaRepository<User, UUID> {
	@Query("SELECT u FROM User u WHERE u.email = :email")
    UserDetails findByEmail(@Param("email") String email);
	
	@Query("SELECT u FROM User u WHERE u.firstName LIKE %:firstName%")
    List<User> searchUser(@Param("firstName") String name);
}