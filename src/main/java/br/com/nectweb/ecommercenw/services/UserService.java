package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.configsSecurity.services.BcryptPasswordService;
import br.com.nectweb.ecommercenw.configsSecurity.services.TokenService;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.CheckDocumentsCPFOrCNPJ;
import br.com.nectweb.ecommercenw.services.utils.CheckLetters;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtils;
import jakarta.persistence.EntityNotFoundException;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;

	@Autowired
	private BcryptPasswordService bcryptPasswordService;
	
	@Autowired
	private TokenService tokenService;

	private UserUtils userUtils = new UserUtils();

	public List<User> findAll() {
		return repository.findAll();
	}

	public User findById(UUID id) {
		Optional<User> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
	}
	
	public User extractDetailsUser(String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String t = tokenService.extractUsername(token);
			User u = new User();
			try {
				u = (User) repository.findByEmail(t);
				return u;
			} catch (Exception e) {
				throw new DBExceptions("Usuário não existe!");
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public List<User> searchUser(String name) {
		if (name == null)
			throw new ResourceNotFoundException("Campo vázio");
		return repository.searchUser(name);
	}

	public User insert(User obj) {
		try {
			CheckLetters cl = new CheckLetters(obj.getNameComplete());
			CheckDocumentsCPFOrCNPJ cpfOrCNPJ = new CheckDocumentsCPFOrCNPJ();
			if (cpfOrCNPJ.isValidDocumentCPFOrCNPJ(obj.getCpfOrCnpj()) == false)
				throw new DBExceptions("CPF ou CNPJ inválido!.");
			boolean verify = cl.CheckLettersForms();
			if (verify == false)
				throw new DBExceptions("Error nome: apenas letras e números.");
			obj.setPassword(bcryptPasswordService.encondePass(obj.getPassword()));
			return repository.save(obj);
		} catch (DataIntegrityViolationException e) {
			throw new DBExceptions("Prodibido usar mesmo e-mail para várias contas!");
		}
	}

	public void delete(UUID id) {
		try {
			repository.deleteById(id);
		} catch (EmptyResultDataAccessException e) {
			throw new ResourceNotFoundException("Usuário não encontrado");
		} catch (DataIntegrityViolationException e) {
			throw new DBExceptions("Proibido deletar uma conta associada a postagens!");
		}
	}

	public User update(User obj, UUID id) {
		try {
			User entity = repository.getReferenceById(id);
			if (id != entity.getId())
				throw new DBExceptions("Acesso proibido!");
			userUtils.updateData(obj, entity);
			return repository.save(entity);
		} catch (DataIntegrityViolationException e) {
			throw new DBExceptions("Error ao atualizar essa conta!");
		} catch (EntityNotFoundException e) {
			throw new ResourceNotFoundException("Usuário não encontrado");
		}
	}
}
