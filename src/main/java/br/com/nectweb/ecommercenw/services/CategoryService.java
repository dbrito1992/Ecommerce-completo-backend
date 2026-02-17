package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.CategoryDTO;
import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.repositories.CategoryRepository;
import br.com.nectweb.ecommercenw.services.utils.CheckLetters;
import br.com.nectweb.ecommercenw.services.utils.interfaces.CategoryInterface;
import jakarta.persistence.EntityNotFoundException;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository repository;
	
	@Autowired
	private CategoryInterface categoryInterface;
	
	public List<CategoryDTO> findAll(){
		 List<Category> categories = repository.findAll();
		
		return categories.stream()
	            .filter(c -> c.getParentCategory() == null)
	            .map(this::convertToDTO)
	            .collect(Collectors.toList());
	}
	
	private CategoryDTO convertToDTO(Category category) {
        List<CategoryDTO> subcategories = category.getSubcategories().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());

        return new CategoryDTO(category.getId(), category.getName(), category.getUrlCategoryFrienly(), subcategories);
    }
	
	public Category findById(UUID id) {
		Optional<Category> obj = repository.findById(id);
		return obj.orElseThrow(()-> new ResourceNotFoundException("Categoria não encontrado"));
	}
	
	public Page<Product> findAllProductsOfCategory(UUID id, int page, int size, Direction sortDirection){
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "mediaReviews"));
		List<Product> products = repository.findAllProductsOfCategory(id, pageable).stream()
				.sorted((r1, r2) -> Double.compare(r2.getMediaReviews(), r1.getMediaReviews()))
				.collect(Collectors.toList());
		
		int start = (int) pageable.getOffset();
	    int end = Math.min((start + pageable.getPageSize()), products.size());
		
		List<Product> paginatedProducts = products.subList(start, end);
		
		return new PageImpl<>(paginatedProducts, pageable, products.size());
	}
	
	public Page<Product> findAllProductsOfAnyCategory(List<String> categories, int page, int size, Direction sortDirection) {
	    Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "name"));

	    if (categories == null || categories.isEmpty()) {
	        return Page.empty();
	    }

	    return repository.searchProductsByAllCategories(categories, pageable);
	}


	public CategoryDTO insert(Category obj) {
	    if (obj != null) {
	        CheckLetters cl = new CheckLetters(obj.getName());
	        boolean verify = cl.CheckLettersForms();
	        if (!verify) {
	            throw new DBExceptions("Erro no nome da Categoria: apenas letras e números são permitidos.");
	        }

	        if (obj.getSubcategories() != null && !obj.getSubcategories().isEmpty()) {
	        	for(Category x : obj.getSubcategories()) {
	        		x = repository.findById(x.getId()).orElseThrow(() -> new DBExceptions("Categoria pai não encontrada."));
		            obj.setParentCategory(x); 
	        	}
	        }

	        obj = repository.save(obj);
	        
	        CategoryDTO catDto = new CategoryDTO(obj.getId(), obj.getName(), null, null);

	        return catDto;
	    }
	    throw new DBExceptions("Campos não podem ser nulos.");
	}

	public CategoryDTO deleteById(UUID id) {
		if(id != null) {
			Category category;
			try {
				category = repository.getReferenceById(id);
				repository.deleteById(id);
				return categoryInterface.convertCatDTO(category);
			}catch (EntityNotFoundException e) {
				throw new ResourceNotFoundException(e.getMessage());
			}catch(DataIntegrityViolationException e){
				throw new DBExceptions("Categoria não pode ser deletada.");
			}
			
		}
		throw new DBExceptions("Campos não pode ser null");
	}
	
	public Category update(UUID id, Category obj) {
		if(id != null) {
			Category entity;
			try {
				entity = repository.getReferenceById(id);
				categoryInterface.updateData(obj, entity);
				return repository.save(entity);
			}catch (EntityNotFoundException e) {
				throw new ResourceNotFoundException(e.getMessage());
			}catch(DataIntegrityViolationException e){
				throw new DBExceptions("Categoria não pode ser deletada.");
			}
			
		}
		throw new DBExceptions("Campos não pode ser null");
	}
}
