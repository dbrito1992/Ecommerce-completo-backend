package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.ProductFavoriteDTO;
import br.com.nectweb.ecommercenw.entities.ProductFavorite;
import br.com.nectweb.ecommercenw.services.ProductFavoriteService;

@RestController
@RequestMapping(value = "/favorities/")
public class ProductFavoriteController {

	@Autowired
	private ProductFavoriteService service;

	@GetMapping
	public ResponseEntity<List<ProductFavorite>> findByUserId(@RequestHeader("Authorization") String token) {
		List<ProductFavorite> obj = service.findByUserId(token);
		return ResponseEntity.ok().body(obj);
	}

	@PostMapping(value = "/{id}")
	public ResponseEntity<ProductFavorite> insert(@PathVariable UUID id, @RequestHeader("Authorization") String token) {
		ProductFavorite obj = service.insert(id, token);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<ProductFavoriteDTO> deleteById(@PathVariable UUID id, @RequestHeader("Authorization") String token) {
		ProductFavoriteDTO obj = service.deleteById(id, token);
		return ResponseEntity.ok().body(obj);
	}
}
