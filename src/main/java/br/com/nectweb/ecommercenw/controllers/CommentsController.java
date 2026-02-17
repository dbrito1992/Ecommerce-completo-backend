package br.com.nectweb.ecommercenw.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.CommentsDTO;
import br.com.nectweb.ecommercenw.entities.Comments;
import br.com.nectweb.ecommercenw.services.CommentsService;

@RestController
@RequestMapping(value = "/comments/")
public class CommentsController {

	@Autowired
	private CommentsService service;

	@GetMapping(value = "/{idProd}")
	public ResponseEntity<Page<Comments>> findByUserId(@PathVariable UUID idProd,
			@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		Page<Comments> obj = service.findCommentsPerProduct(idProd, page, size, sortDirection);
		return ResponseEntity.ok().body(obj);
	}

	@PostMapping(value = "/{idProd}")
	public ResponseEntity<Comments> insert(@RequestHeader("Authorization") String token, @PathVariable UUID idProd,
			@RequestBody Comments obj) {
		obj = service.insert(token, idProd, obj);
		return ResponseEntity.ok().body(obj);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<Comments> update(@RequestHeader("Authorization") String token, @PathVariable UUID id,
			@RequestBody Comments obj) {
		obj = service.update(token, id, obj);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<CommentsDTO> delete(@RequestHeader("Authorization") String token, @PathVariable UUID id) {
		return ResponseEntity.ok().body(service.deleteById(token, id));
	}
}
