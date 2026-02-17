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

import br.com.nectweb.ecommercenw.DTOS.CorreiosDTO;
import br.com.nectweb.ecommercenw.entities.Correios;
import br.com.nectweb.ecommercenw.services.CorreiosService;

@RestController
@RequestMapping(value = "/correios/")
public class CorreiosController {

	@Autowired
	private CorreiosService service;

	@GetMapping
	public ResponseEntity<List<Correios>> findAll() {
		List<Correios> obj = service.findAll();
		return ResponseEntity.ok().body(obj);
	}

	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<Correios> insert(@RequestHeader("Authorization") String token, @RequestBody Correios obj) {
		obj = service.insert(token, obj);
		return ResponseEntity.ok().body(obj);
	}

	@DeleteMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<CorreiosDTO> deleteById(@RequestHeader("Authorization") String token, @PathVariable UUID id) {
		CorreiosDTO obj = service.deleteById(token, id);
		return ResponseEntity.ok().body(obj);
	}

	@PutMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<Correios> update(@RequestHeader("Authorization") String token, @PathVariable UUID id,
			@RequestBody Correios obj) {
		obj = service.update(token, id, obj);
		return ResponseEntity.ok().body(obj);
	}
}
