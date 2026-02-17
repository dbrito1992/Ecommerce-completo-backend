package br.com.nectweb.ecommercenw.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.Reviews;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.ReviewsRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class ReviewsService {

	@Autowired
	private ReviewsRepository repository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private UserUtilsInterface userUtilsInterface;

	public Page<Reviews> findReviewsPerProduct(UUID id, int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "createdAt"));
		return repository.findReviewsPerProduct(id, pageable);
	}
	
	public Reviews insert(String token, UUID idProd, Reviews obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost != null) {
				Product prod = productRepository.findById(idProd).orElseThrow(()-> new DBExceptions("Produto não existe"));
				
				for(Reviews x : prod.getReviews()) {
					if(x.getUser().getId().equals(userPost.getId())) throw new DBExceptions("Esta avaliação já existe para o usuário especificado.");
				}
				
				try {
					Reviews entity = new Reviews(null, obj.getStars());
					entity.setProduct(prod);
					entity.setUser(userPost);
					entity = repository.save(entity);
					return entity;
				}catch(Exception e) {
					throw new DBExceptions(e.getLocalizedMessage());
				}
			}
		}
		throw new DBExceptions("Token inválido");
	}
	
	public Reviews update(String token, UUID id, Reviews obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost != null) {
				Reviews rvws = repository.findById(id).orElseThrow(()-> new DBExceptions("Comentário não existe"));
				
				if(userPost.getId() != rvws.getUser().getId()) throw new DBExceptions("Usuário inválido");
				
				try {					
					rvws.setStars(obj.getStars());
					rvws = repository.save(rvws);
					return rvws;
				}catch(Exception e) {
					throw new DBExceptions(e.getLocalizedMessage());
				}
			}
		}
		throw new DBExceptions("Token inválido");
	}

}
