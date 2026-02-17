package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.entities.User;

public interface UserUtilsInterface {

	User updateData(User obj, User entity);
	
	public String findByToken(String token);
}
