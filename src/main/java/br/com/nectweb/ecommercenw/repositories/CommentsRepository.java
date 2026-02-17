package br.com.nectweb.ecommercenw.repositories;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.Comments;

public interface CommentsRepository extends JpaRepository<Comments, UUID> {
	@Query("SELECT c FROM Comments c JOIN c.product p WHERE p.id = :id")
    Page<Comments> findCommentsPerProduct(@Param("id") UUID id, Pageable pageable);
}