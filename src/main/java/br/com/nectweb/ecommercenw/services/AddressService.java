package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.AddressDTO;
import br.com.nectweb.ecommercenw.entities.Address;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.AddressRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.AddressInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class AddressService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private AddressInterface addressInterface;

	public List<Address> findAllByUser(String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			try {
				List<Address> obj = addressRepository.findByUserAddress(userPost.getId());
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public Address insert(String token, Address obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			try {
				if (userPost.getAddresses().isEmpty()) {
					obj.setDefaultAddress(true);
				} else {
					obj.setDefaultAddress(false);
				}
				obj.setUser(userPost);
				obj = addressRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public AddressDTO deleteById(String token, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Address obj = addressRepository.findById(id).orElseThrow(() -> new DBExceptions("Endereço não existe!"));
			if (userPost.getId() != obj.getUser().getId())
				throw new DBExceptions("Sem Permissão!");
			try {
				AddressDTO objDTO = addressInterface.convertDTO(obj);
				addressRepository.delete(obj);
				return objDTO;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public Address update(String token, UUID id, Address entity) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			Address obj = addressRepository.findById(id).orElseThrow(() -> new DBExceptions("Endereço não existe!"));
			if (userPost.getId() != obj.getUser().getId())
				throw new DBExceptions("Sem Permissão!");
			try {
				List<Address> oldDefaultAddress = addressRepository.findByUserAddress(userPost.getId());
				if (entity.getIsDefaultAddress() == true) {
					for (Address x : oldDefaultAddress) {
						if (x.getIsDefaultAddress()) {
							x.setDefaultAddress(false);
						}
					}
					addressRepository.saveAll(oldDefaultAddress);
				} else {
	                boolean hasOtherDefault = oldDefaultAddress.stream()
	                        .anyMatch(address -> !address.getId().equals(id) && address.getIsDefaultAddress());

	                if (!hasOtherDefault) {
	                    throw new DBExceptions("Deve haver pelo menos um endereço padrão!");
	                }
				}

				obj = addressInterface.updateAddress(obj, entity);
				obj = addressRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}
}
