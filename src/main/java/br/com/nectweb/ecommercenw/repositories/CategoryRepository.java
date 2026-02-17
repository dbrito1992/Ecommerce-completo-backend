package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.Product;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
	@Query("SELECT p FROM Product p JOIN p.categories c WHERE c.id = :ctId")
	Page<Product> findAllProductsOfCategory(@Param("ctId") UUID ctId, Pageable pageable);
	
	@Query("""
		    SELECT DISTINCT p FROM Product p 
		    JOIN p.categories c 
		    WHERE c.urlCategoryFrienly IN :categories
		    GROUP BY p.id
		    HAVING COUNT(DISTINCT c.id) = (SELECT COUNT(*) FROM Category c2 WHERE c2.urlCategoryFrienly IN :categories)
		""")
		Page<Product> searchProductsByAllCategories(
		    @Param("categories") List<String> categories,
		    Pageable pageable
		);

	
	@Query("SELECT p FROM Product p JOIN p.categories c WHERE c.id = :ctId")
	List<Product> updateProductsPerCategory(@Param("ctId") UUID id);
}