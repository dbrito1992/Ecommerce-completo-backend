package br.com.nectweb.ecommercenw.repositories;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {
	@Query("SELECT p FROM Product p WHERE p.name LIKE %:name%")
	Page<Product> searchProduct(@Param("name") String name, Pageable pageable);
	
	@Query("SELECT p FROM Product p WHERE p.urlProductFrienly = :urlProductFrienly")
	Product searchProductName(@Param("urlProductFrienly") String urlProductFrienly);
	
	@Query("SELECT p FROM Product p WHERE p.discount > 0")
	Page<Product> listProductsSale(Pageable pageable);
	
	@Query("SELECT p FROM Product p JOIN p.categories c WHERE p.discount > 0 AND c.id = :idCate")
	Page<Product> listProductsSalePerCategory(UUID idCate, Pageable pageable);
}