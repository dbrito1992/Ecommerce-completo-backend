package br.com.nectweb.ecommercenw.controllers;

import java.util.Arrays;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.CategoryDTO;
import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.services.CategoryService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping(value = "/categories/")
public class CategoryController {

	@Autowired
	private CategoryService service;
	
	@GetMapping
	public ResponseEntity<List<CategoryDTO>> findAll(){
		List<CategoryDTO> obj = service.findAll();
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<Category> findById(@PathVariable UUID id){
		Category obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping(value = "/products-of-category/{id}")
	public ResponseEntity<Page<Product>> postingsOfCategory(@PathVariable UUID id,@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		return ResponseEntity.ok(service.findAllProductsOfCategory(id, page, size, sortDirection));
	}
	
	@GetMapping(value = "/products-of-category-name/**")
	public ResponseEntity<Page<Product>> postingsOfCategoryUrl(
	        HttpServletRequest request,
	        @RequestParam(value = "page", defaultValue = "0") Integer page,
	        @RequestParam(value = "size", defaultValue = "24") Integer size,
	        @RequestParam(value = "direction", defaultValue = "desc") String direction) {

	    var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;

	    String fullUrl = request.getRequestURI().replace("/categories/products-of-category-name/", "");

	    List<String> categories = Arrays.asList(fullUrl.split("/"));

	    return ResponseEntity.ok(service.findAllProductsOfAnyCategory(categories, page, size, sortDirection));
	}



	@PostMapping
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public CategoryDTO insert(@RequestBody Category obj) {
		CategoryDTO objDto = service.insert(obj);
		return objDto;
	}
	
	@DeleteMapping(value = "/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<?> delete(@PathVariable UUID id) {
		CategoryDTO obj = service.deleteById(id);
		return ResponseEntity.ok().body(obj);
	}
	
	@PutMapping(value ="/{id}")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN')")
	public ResponseEntity<Category> update(@PathVariable UUID id, @RequestBody Category obj) {
		obj = service.update(id, obj);
		return ResponseEntity.ok().body(obj);
	}
}
