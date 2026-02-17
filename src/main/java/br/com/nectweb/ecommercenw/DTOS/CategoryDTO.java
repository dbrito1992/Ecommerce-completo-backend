package br.com.nectweb.ecommercenw.DTOS;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CategoryDTO {
	private UUID id;
	private String name;
	private String urlCategoryFrienly;
	private List<CategoryDTO> subcategories = new ArrayList<>();
	
	public CategoryDTO() {}

	public CategoryDTO(UUID id, String name, String urlCategoryFrienly, List<CategoryDTO> subcategories) {
		super();
		this.id = id;
		this.name = name;
		this.urlCategoryFrienly = urlCategoryFrienly;
		this.subcategories = subcategories;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUrlCategoryFrienly() {
		return urlCategoryFrienly;
	}

	public void setUrlCategoryFrienly(String urlCategoryFrienly) {
		this.urlCategoryFrienly = urlCategoryFrienly;
	}

	public List<CategoryDTO> getSubcategories() {
		return subcategories;
	}

	public void setSubcategories(List<CategoryDTO> subcategories) {
		this.subcategories = subcategories;
	}
	
}
