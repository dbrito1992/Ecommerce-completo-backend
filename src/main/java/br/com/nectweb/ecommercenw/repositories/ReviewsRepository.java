package br.com.nectweb.ecommercenw.repositories;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.Reviews;

public interface ReviewsRepository extends JpaRepository<Reviews, UUID> {
	@Query("SELECT r FROM Reviews r JOIN r.product p WHERE p.id = :id")
    Page<Reviews> findReviewsPerProduct(@Param("id") UUID id, Pageable pageable);
}