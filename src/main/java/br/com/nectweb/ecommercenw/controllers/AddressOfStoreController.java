package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.AddressOfStoreDTO;
import br.com.nectweb.ecommercenw.entities.AddressOfStore;
import br.com.nectweb.ecommercenw.services.AddressOfStoreService;

@RestController
@RequestMapping(value = "/address-of-store/")
public class AddressOfStoreController {

	@Autowired
	private AddressOfStoreService service;

	@GetMapping
	public ResponseEntity<List<AddressOfStore>> findByUserId() {
		List<AddressOfStore> obj = service.findAllByUser();
		return ResponseEntity.ok().body(obj);
	}

	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<AddressOfStore> insert(@RequestHeader("Authorization") String token, @RequestBody AddressOfStore obj) {
		obj = service.insert(token, obj);
		return ResponseEntity.ok().body(obj);
	}

	@DeleteMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<AddressOfStoreDTO> insert(@RequestHeader("Authorization") String token, @PathVariable UUID id) {
		AddressOfStoreDTO obj = service.deleteById(token, id);
		return ResponseEntity.ok().body(obj);
	}

	@PutMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<AddressOfStore> update(@RequestHeader("Authorization") String token, @PathVariable UUID id,
			@RequestBody AddressOfStore obj) {
		obj = service.update(token, id, obj);
		return ResponseEntity.ok().body(obj);
	}
}
