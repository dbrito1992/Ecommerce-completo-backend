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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.AttributesProductsAvailablesDTO;
import br.com.nectweb.ecommercenw.entities.AttributesProductsAvailables;
import br.com.nectweb.ecommercenw.services.AttributesProductsAvailablesService;

@RestController
@RequestMapping(value = "/attributes/")
public class AttributesProductsAvailablesController {

	@Autowired
	private AttributesProductsAvailablesService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Page<AttributesProductsAvailables>> findAll(@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.findAll(page, size, sortDirection));
	}

	@GetMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<AttributesProductsAvailables> findById(@PathVariable UUID id) {
		AttributesProductsAvailables obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<AttributesProductsAvailables> insert(@RequestBody AttributesProductsAvailables obj){
		obj = service.insert(obj);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<AttributesProductsAvailablesDTO> delete(@PathVariable UUID id){
		AttributesProductsAvailablesDTO obj = service.delete(id);
		return ResponseEntity.ok().body(obj);
	}

}
