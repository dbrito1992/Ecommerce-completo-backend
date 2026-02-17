package br.com.nectweb.ecommercenw.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.nectweb.ecommercenw.DTOS.GalleryDTO;
import br.com.nectweb.ecommercenw.entities.Gallery;
import br.com.nectweb.ecommercenw.entities.GalleryCarousel;
import br.com.nectweb.ecommercenw.services.GaleryService;

@RestController
@RequestMapping(value = "/galleries/")
public class GaleryController {

	@Autowired
	private GaleryService service;

	@GetMapping
	public ResponseEntity<List<Gallery>> findAll() {
		List<Gallery> obj = service.findAll();
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/carousel/")
	public ResponseEntity<List<GalleryCarousel>> findAllGalleryCarousel() {
		List<GalleryCarousel> obj = service.findAllGalleryCarousel();
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<Gallery> findById(@PathVariable UUID id) {
		Gallery obj = service.findById(id);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/images/")
	public ResponseEntity<Page<GalleryDTO>> findAllImageUser(@RequestHeader("Authorization") String token,
			@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "24") Integer size,
			@RequestParam(value = "direction", defaultValue = "desc") String direction) {
		var sortDirection = "desc".equalsIgnoreCase(direction) ? Direction.DESC : Direction.ASC;
		Page<GalleryDTO> obj = service.findAllImageUser(token, page, size, sortDirection);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/image/{fileName}")
	public ResponseEntity<Resource> getImage(@PathVariable("fileName") String fileName) {
		MediaType contentType = service.getContentType(fileName);
		Resource resource = service.getResource(fileName);
		return ResponseEntity.ok().contentType(contentType).body(resource);
	}

	@PostMapping(value = "/{idProd}")
	public ResponseEntity<Gallery> insert(@RequestParam(name = "images") MultipartFile file,
			@RequestHeader("Authorization") String token, @PathVariable UUID idProd) {
		Gallery obj = service.insertGalleryProducts(file, token, idProd);
		return ResponseEntity.ok().body(obj);
	}

	@PostMapping(value = "/carousel/")
	public ResponseEntity<Gallery> insert(@RequestParam(name = "images") MultipartFile file,
			@RequestHeader("Authorization") String token, @RequestParam(name = "altDesc") String altDesc,
			@RequestParam(name = "priceProdcut") Double priceProdcut,
			@RequestParam(name = "linkProduct") String linkProduct,
			@RequestParam(name = "msg") String msg) {
		Gallery obj = service.insertGalleryCarousel(file, token, altDesc, linkProduct, priceProdcut, msg);
		return ResponseEntity.ok().body(obj);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<GalleryDTO> delete(@PathVariable UUID id, @RequestHeader("Authorization") String token) {
		GalleryDTO obj = service.deleteImage(id, token);
		return ResponseEntity.ok().body(obj);
	}
}
