package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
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
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.CouponDTO;
import br.com.nectweb.ecommercenw.entities.Coupon;
import br.com.nectweb.ecommercenw.services.CouponService;

@RestController
@RequestMapping(value = "/coupons/")
public class CouponController {

	@Autowired
	private CouponService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Page<Coupon>> findAll(@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.findAll(page, size, sortDirection));
	}

	@GetMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Coupon> findById(@PathVariable UUID id) {
		Coupon obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping(value = "/coupon-customer")
	public ResponseEntity<List<Coupon>> findByCouponClientId(@RequestHeader("Authorization") String token) {
		List<Coupon> obj = service.findByCouponClientId(token);
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<Coupon> insert(@RequestBody Coupon obj) {
		obj = service.insert(obj);
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping(value = "/add-coupon-order/{idOrder}/{idCoupon}")
	public ResponseEntity<Coupon> insert(@PathVariable UUID idOrder, @PathVariable UUID idCoupon, @RequestHeader("Authorization") String token) {
		Coupon obj = service.insertCouponInOrder(idOrder, idCoupon, token);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_SELLER')")
	public ResponseEntity<CouponDTO> insert(@PathVariable UUID id) {
		CouponDTO obj = service.delete(id);
		return ResponseEntity.ok().body(obj);
	}
	
	@DeleteMapping(value = "/delete-coupon-order/{idOrder}/{idCoupon}")
	public ResponseEntity<Coupon> delete(@PathVariable UUID idOrder, @PathVariable UUID idCoupon, @RequestHeader("Authorization") String token) {
		Coupon obj = service.deleteCouponInOrder(idOrder, idCoupon, token);
		return ResponseEntity.ok().body(obj);
	}

}
