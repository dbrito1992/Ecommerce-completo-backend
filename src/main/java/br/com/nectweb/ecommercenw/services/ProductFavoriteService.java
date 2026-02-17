package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.ProductFavoriteDTO;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.ProductFavorite;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.ProductFavoriteRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.ProductFavoriteInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class ProductFavoriteService {

	@Autowired
	private ProductFavoriteRepository favoriteRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;
	
	@Autowired
	private ProductFavoriteInterface favoriteInterface;

	public List<ProductFavorite> findByUserId(String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			try {
				List<ProductFavorite> obj = favoriteRepository.findByUserProductFavorities(userPost.getId());
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public ProductFavorite insert(UUID idProd, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			Product prod = productRepository.findById(idProd)
					.orElseThrow(() -> new DBExceptions("Produto não encontrado!"));
			ProductFavorite obj;

			List<ProductFavorite> produFStmt = favoriteRepository.findAll();

			for (ProductFavorite x : produFStmt) {
				if (x.getProduct().getId() == idProd)
					throw new DBExceptions("Produto já adicionado!");
			}

			try {
				obj = new ProductFavorite(null, userPost, prod);
				obj = favoriteRepository.save(obj);
				return obj;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public ProductFavoriteDTO deleteById(UUID idFavorite, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			ProductFavorite obj = favoriteRepository.findById(idFavorite)
					.orElseThrow(() -> new DBExceptions("Favorito não encontrado!"));

			if (userPost.getId().equals(obj.getUser().getId())) {

				try {
					ProductFavoriteDTO objDTO = favoriteInterface.convertDTO(obj);
					favoriteRepository.delete(obj);
					return objDTO;
				} catch (Exception e) {
					throw new DBExceptions(e.getLocalizedMessage());
				}
			}
			throw new DBExceptions("Solicitação proibida.");
		}
		throw new DBExceptions("Token inválido");
	}
}
