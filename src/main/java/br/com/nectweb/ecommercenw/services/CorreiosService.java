package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.CorreiosDTO;
import br.com.nectweb.ecommercenw.entities.Correios;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.UserRole;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.CorreiosRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.CorreiosInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class CorreiosService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private CorreiosRepository correiosRepository;

	@Autowired
	private CorreiosInterface correiosInterface;

	public List<Correios> findAll() {
		try {
			List<Correios> obj = correiosRepository.findAll();
			return obj;
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}

	public Correios insert(String token, Correios obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost.getUserRole() != UserRole.ADMIN) throw new DBExceptions("Acesso proibido!");
			
			List<Correios> cStmt = correiosRepository.findAll();

			if(cStmt.size() > 0) throw new DBExceptions("So pode inserir uma única vez");

			try {
				obj = correiosRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public CorreiosDTO deleteById(String token, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Correios obj = correiosRepository.findById(id).orElseThrow(() -> new DBExceptions("Dados não existe!"));
			
			if(userPost.getUserRole() != UserRole.ADMIN) throw new DBExceptions("Acesso proibido!");
			
			try {
				CorreiosDTO objDTO = correiosInterface.responseCredencialDelete(obj);
				correiosRepository.delete(obj);
				return objDTO;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public Correios update(String token, UUID id, Correios entity) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			Correios obj = correiosRepository.findById(id).orElseThrow(() -> new DBExceptions("Dados não existe!"));
			
			if(userPost.getUserRole() != UserRole.ADMIN) throw new DBExceptions("Acesso proibido!");
			
			try {
				obj = correiosInterface.updateCorreios(obj, entity);
				obj = correiosRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}
}
