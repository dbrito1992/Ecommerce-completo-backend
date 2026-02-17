package br.com.nectweb.ecommercenw.services.utils.interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.configsSecurity.services.TokenService;
import br.com.nectweb.ecommercenw.entities.User;

@Service
public class UserUtils implements UserUtilsInterface {
	
	@Autowired
	private TokenService jwUtil;

	@Override
	public User updateData(User obj, User entity) {
		entity.setFirstName(obj.getFirstName());
		entity.setLastName(obj.getLastName());
		entity.setCpfOrCnpj(obj.getCpfOrCnpj());
		entity.setPhone(obj.getPhone());
		entity.setBirthDay(obj.getBirthDay());
		
		return entity;
	}
	
	@Override
	public String findByToken(String token) {
		String obj = jwUtil.extractUsername(token);
		return obj;
	}
}
