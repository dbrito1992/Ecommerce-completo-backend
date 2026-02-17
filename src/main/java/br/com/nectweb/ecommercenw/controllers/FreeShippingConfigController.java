package br.com.nectweb.ecommercenw.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.entities.FreeShippingConfig;
import br.com.nectweb.ecommercenw.services.FreeShippingConfigService;

@RestController
@RequestMapping(value = "/free-shipping-config/")
public class FreeShippingConfigController {

	@Autowired
	private FreeShippingConfigService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<List<FreeShippingConfig>> findAll() {
		List<FreeShippingConfig> obj = service.findAll();
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<FreeShippingConfig> insertOrUpdate(@RequestBody FreeShippingConfig obj) {
		obj = service.insertOrUpdate(obj);
		return ResponseEntity.ok().body(obj);
	}

}
