package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.nectweb.ecommercenw.entities.Gallery;
import br.com.nectweb.ecommercenw.entities.GalleryCarousel;

public interface GalleryRepository extends JpaRepository<Gallery, UUID> {
	@Query("SELECT g FROM GalleryCarousel g")
    List<GalleryCarousel> findAllGalleryCarousel();
}