package br.com.nectweb.ecommercenw.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.entities.Reviews;
import br.com.nectweb.ecommercenw.services.ReviewsService;

@RestController
@RequestMapping(value = "/reviews/")
public class ReviewsController {

	@Autowired
	private ReviewsService service;

	@GetMapping(value = "/{idProd}")
	public ResponseEntity<Page<Reviews>> findByUserId(@PathVariable UUID idProd,
			@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		Page<Reviews> obj = service.findReviewsPerProduct(idProd, page, size, sortDirection);
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping(value = "/{idProd}")
	public ResponseEntity<Reviews> insert(@RequestHeader("Authorization") String token, @PathVariable UUID idProd, @RequestBody Reviews obj) {
		obj = service.insert(token, idProd, obj);
		return ResponseEntity.ok().body(obj);
	}
	
	@PutMapping(value = "/{id}")
	public ResponseEntity<Reviews> update(@RequestHeader("Authorization") String token, @PathVariable UUID id,
			@RequestBody Reviews obj) {
		obj = service.update(token, id, obj);
		return ResponseEntity.ok().body(obj);
	}
}
