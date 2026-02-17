package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.entities.InterestFreeInstallments;
import br.com.nectweb.ecommercenw.services.InterestFreeInstallmentsService;

@RestController
@RequestMapping(value = "/interestFreeInstallments/")
public class InterestFreeInstallmentsController {

	@Autowired
	private InterestFreeInstallmentsService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<List<InterestFreeInstallments>> findAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<InterestFreeInstallments> update(@PathVariable UUID id, @RequestBody InterestFreeInstallments obj) {
		return ResponseEntity.ok(service.update(id, obj));
	}
}
