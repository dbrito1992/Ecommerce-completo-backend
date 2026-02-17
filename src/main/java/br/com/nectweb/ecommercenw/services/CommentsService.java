package br.com.nectweb.ecommercenw.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.CommentsDTO;
import br.com.nectweb.ecommercenw.entities.Comments;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.CommentsRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class CommentsService {

	@Autowired
	private CommentsRepository repository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private UserUtilsInterface userUtilsInterface;

	public Page<Comments> findCommentsPerProduct(UUID id, int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "createdAt"));
		return repository.findCommentsPerProduct(id, pageable);
	}
	
	public Comments insert(String token, UUID idProd, Comments obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost != null) {
				Product prod = productRepository.findById(idProd).orElseThrow(()-> new DBExceptions("Produto não existe"));
				
				for(Comments x : prod.getComments()) {
					if(x.getUser().getId().equals(userPost.getId())) throw new DBExceptions("Este comentário já existe para o usuário especificado.");
				}
				
				try {
					Comments entity = new Comments(null, obj.getComments());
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
	
	public Comments update(String token, UUID id, Comments obj) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost != null) {
				Comments cmts = repository.findById(id).orElseThrow(()-> new DBExceptions("Comentário não existe"));
				
				if(userPost.getId() != cmts.getUser().getId()) throw new DBExceptions("Usuário inválido");
				
				try {					
					cmts.setComments(obj.getComments());
					cmts = repository.save(cmts);
					return cmts;
				}catch(Exception e) {
					throw new DBExceptions(e.getLocalizedMessage());
				}
			}
		}
		throw new DBExceptions("Token inválido");
	}
	
	public CommentsDTO deleteById(String token, UUID id) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			
			if(userPost != null) {
				Comments cmts = repository.findById(id).orElseThrow(()-> new DBExceptions("Comentário não existe"));
				
				if(userPost.getId() != cmts.getUser().getId()) throw new DBExceptions("Usuário inválido");
				
				try {					
					repository.delete(cmts);
					CommentsDTO cmtsDto = new CommentsDTO(cmts.getId(), cmts.getComments());
					return cmtsDto;
				}catch(Exception e) {
					throw new DBExceptions(e.getLocalizedMessage());
				}
			}
		}
		throw new DBExceptions("Token inválido");
	}

}
