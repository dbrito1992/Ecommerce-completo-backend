package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.ProductFavorite;

public interface ProductFavoriteRepository extends JpaRepository<ProductFavorite, UUID> {
	@Query("SELECT p FROM ProductFavorite p WHERE p.user.id = :id AND p.product.quantity > 0")
    List<ProductFavorite> findByUserProductFavorities(@Param("id") UUID id);
}