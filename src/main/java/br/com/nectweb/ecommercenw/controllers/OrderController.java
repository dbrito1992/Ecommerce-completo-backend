package br.com.nectweb.ecommercenw.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

import br.com.nectweb.ecommercenw.DTOS.OrderDTO;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.services.OrderService;

@RestController
@RequestMapping(value = "/orders/")
public class OrderController {

	@Autowired
	private OrderService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Page<Order>> findAll(@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		Page<Order> obj = service.findAll(page, size, sortDirection);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Order> findById(@PathVariable UUID id) {
		Order obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	}
	
	@PutMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Order> update(@PathVariable UUID id, @RequestBody Order obj, @RequestHeader("Authorization") String token) {
		obj = service.update(id, obj, token);
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping
	public ResponseEntity<Order> insert(@RequestBody Order obj, @RequestHeader("Authorization") String token) {
		obj = service.insert(obj, token);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<OrderDTO> deleteById(@PathVariable UUID id, @RequestHeader("Authorization") String token){
		OrderDTO obj = service.deleteById(id, token);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/deleteitem/{id}")
	public ResponseEntity<OrderDTO> deleteItemById(@PathVariable UUID id, @RequestHeader("Authorization") String token){
		OrderDTO obj = service.deleteItemById(id, token);
		return ResponseEntity.ok().body(obj);
	}
}
