package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.AddressDTO;
import br.com.nectweb.ecommercenw.entities.Address;
import br.com.nectweb.ecommercenw.services.AddressService;

@RestController
@RequestMapping(value = "/address/")
public class AddressController {

	@Autowired
	private AddressService service;

	@GetMapping
	public ResponseEntity<List<Address>> findByUserId(@RequestHeader("Authorization") String token) {
		List<Address> obj = service.findAllByUser(token);
		return ResponseEntity.ok().body(obj);
	}

	@PostMapping
	public ResponseEntity<Address> insert(@RequestHeader("Authorization") String token, @RequestBody Address obj) {
		obj = service.insert(token, obj);
		return ResponseEntity.ok().body(obj);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<AddressDTO> insert(@RequestHeader("Authorization") String token, @PathVariable UUID id) {
		AddressDTO obj = service.deleteById(token, id);
		return ResponseEntity.ok().body(obj);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<Address> update(@RequestHeader("Authorization") String token, @PathVariable UUID id,
			@RequestBody Address obj) {
		obj = service.update(token, id, obj);
		return ResponseEntity.ok().body(obj);
	}
}
