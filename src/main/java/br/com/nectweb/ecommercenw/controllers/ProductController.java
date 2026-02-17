package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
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

import br.com.nectweb.ecommercenw.DTOS.DiscountProductCategorieDTO;
import br.com.nectweb.ecommercenw.DTOS.ProductDTO;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.services.ProductService;

@RestController
@RequestMapping(value = "/products/")
public class ProductController {

	@Autowired
	private ProductService service;

	@GetMapping
	public ResponseEntity<Page<Product>> findAll(@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.findAll(page, size, sortDirection));
	}
	
	@GetMapping(value = "/products-sale")
	public ResponseEntity<Page<Product>> listProductsSale(@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.listProductsSale(page, size, sortDirection));
	}
	
	@GetMapping(value = "/products-sale/{idCate}")
	public ResponseEntity<Page<Product>> listProductsSale(@PathVariable UUID idCate, @RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.listProductsSalePerCategory(idCate, page, size, sortDirection));
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<Product> findById(@PathVariable UUID id) {
		Product obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/details/{url}")
	public ResponseEntity<Product> findByUrlFrienly(@PathVariable String url) {
		Product obj = service.findByUrlFrienly(url);
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping(value = "/best-sellers/")
	public ResponseEntity<Page<Product>> bestSeller(@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.bestSellers(page, size, sortDirection));
	}

	@GetMapping(value = "/search/{name}")
	public ResponseEntity<Page<Product>> searchProduct(@PathVariable String name,
			@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.searchProduct(name, page, size, sortDirection));
	}

	@PostMapping
	public ResponseEntity<Product> insert(@RequestHeader("Authorization") String token, @RequestBody Product obj) {
		obj = service.insert(token, obj);
		return ResponseEntity.ok().body(obj);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<Product> update(@RequestHeader("Authorization") String token, @RequestBody Product obj,
			@PathVariable UUID id) {
		obj = service.Update(token, obj, id);
		return ResponseEntity.ok().body(obj);
	}

	@PutMapping(value = "/prod-cat/{id}")
	public ResponseEntity<List<Product>> updateProductsPerCategory(@RequestHeader("Authorization") String token,
			@RequestBody DiscountProductCategorieDTO obj, @PathVariable UUID id) {
		List<Product> prods = service.UpdateProductPerCategory(token, obj, id);
		return ResponseEntity.ok().body(prods);
	}
	
	@PostMapping(value = "/prod-dup/{id}")
	public ResponseEntity<Product> duplicated(@RequestHeader("Authorization") String token, @PathVariable UUID id) {
		Product prods = service.duplicated(token, id);
		return ResponseEntity.ok().body(prods);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<ProductDTO> delete(@RequestHeader("Authorization") String token, @PathVariable UUID id) {
		var obj = service.delete(token, id);
		return ResponseEntity.ok().body(obj);
	}
}
