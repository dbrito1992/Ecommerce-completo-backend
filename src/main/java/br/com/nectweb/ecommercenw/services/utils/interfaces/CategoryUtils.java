package br.com.nectweb.ecommercenw.services.utils.interfaces;

import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.CategoryDTO;
import br.com.nectweb.ecommercenw.entities.Category;

@Service
public class CategoryUtils implements CategoryInterface {

	@Override
	public void updateData(Category obj, Category entity) {
		entity.setName(obj.getName());
		
	}
	
	@Override
	public CategoryDTO convertCatDTO(Category category) {
		CategoryDTO cat = new CategoryDTO();
		cat.setId(category.getId());
		cat.setName(category.getName());
		return cat;
	}
}
