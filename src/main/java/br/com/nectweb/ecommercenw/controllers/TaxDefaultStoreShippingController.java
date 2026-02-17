package br.com.nectweb.ecommercenw.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.entities.TaxDefaultStoreShipping;
import br.com.nectweb.ecommercenw.services.TaxDefaultStoreShippingService;

@RestController
@RequestMapping(value = "/tax-default-store/")
public class TaxDefaultStoreShippingController {

	@Autowired
	private TaxDefaultStoreShippingService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<Optional<TaxDefaultStoreShipping>> findAll() {
		Optional<TaxDefaultStoreShipping> obj = service.findTax();
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<TaxDefaultStoreShipping> insertOrUpdate(@RequestBody TaxDefaultStoreShipping obj) {
		obj = service.insertOrUpdate(obj);
		return ResponseEntity.ok().body(obj);
	}

}
