package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.AddressOfStoreDTO;
import br.com.nectweb.ecommercenw.entities.AddressOfStore;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.UserRole;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.AddressOfStoreRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.AddressInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class AddressOfStoreService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private AddressOfStoreRepository addressOfStoreRepository;

	@Autowired
	private AddressInterface addressInterface;

	public List<AddressOfStore> findAllByUser() {
		try {
			List<AddressOfStore> obj = addressOfStoreRepository.findAll();
			return obj;
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}

	public AddressOfStore insert(String token, AddressOfStore obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost.getUserRole() != UserRole.ADMIN) throw new DBExceptions("Acesso proibido!");
			
			List<AddressOfStore> adStmt = addressOfStoreRepository.findAll();
			
			if(adStmt.size() > 0) throw new DBExceptions("So pode inserir uma única vez");

			try {
				obj = addressOfStoreRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public AddressOfStoreDTO deleteById(String token, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			AddressOfStore obj = addressOfStoreRepository.findById(id).orElseThrow(() -> new DBExceptions("Endereço não existe!"));
			
			if(userPost.getUserRole() != UserRole.ADMIN) throw new DBExceptions("Acesso proibido!");
			
			try {
				AddressOfStoreDTO objDTO = addressInterface.convertOfStoreDTO(obj);
				addressOfStoreRepository.delete(obj);
				return objDTO;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public AddressOfStore update(String token, UUID id, AddressOfStore entity) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			AddressOfStore obj = addressOfStoreRepository.findById(id).orElseThrow(() -> new DBExceptions("Endereço não existe!"));
			
			if(userPost.getUserRole() != UserRole.ADMIN) throw new DBExceptions("Acesso proibido!");
			
			try {
				obj = addressInterface.updateAddressOfStore(obj, entity);
				obj = addressOfStoreRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}
}
