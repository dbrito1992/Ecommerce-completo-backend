package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.ShippingsRequestDTO;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.entities.ShippingTax;
import br.com.nectweb.ecommercenw.services.ShippingTaxService;

@RestController
@RequestMapping(value = "/shipping-tax/")
public class ShippingTaxController {

	@Autowired
	private ShippingTaxService service;

	@PostMapping(value = "/{id}")
	public ResponseEntity<Order> insert(@PathVariable UUID id, @RequestHeader("Authorization") String token,
			@RequestBody ShippingTax obj) {
		Order order = service.insert(id, token, obj);
		return ResponseEntity.ok().body(order);
	}
	
	@PostMapping(value = "/correios/{id}")
	public ResponseEntity<Order> insert(@PathVariable UUID id, @RequestHeader("Authorization") String token,
			@RequestBody double priceTotal) {
		Order order = service.insertCorreios(id, token, priceTotal);
		return ResponseEntity.ok().body(order);
	}
	
	@GetMapping(value = "/taxs/{idOrder}")
	public ResponseEntity<List<ShippingsRequestDTO>> getShippings(@RequestHeader("Authorization") String token, @PathVariable UUID idOrder){
		List<ShippingsRequestDTO> obj = service.getShippings(token, idOrder);
		
		return ResponseEntity.ok().body(obj);
	}

}
