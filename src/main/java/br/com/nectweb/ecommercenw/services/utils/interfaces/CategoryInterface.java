package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.DTOS.CategoryDTO;
import br.com.nectweb.ecommercenw.entities.Category;

public interface CategoryInterface {

	void updateData(Category obj, Category entity);
	CategoryDTO convertCatDTO(Category category);
}
