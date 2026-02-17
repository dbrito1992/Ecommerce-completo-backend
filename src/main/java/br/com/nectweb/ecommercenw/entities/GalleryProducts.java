package br.com.nectweb.ecommercenw.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonTypeName;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_gallery_products_ids")
@JsonTypeName("galleryproducts")
public class GalleryProducts extends Gallery {
	private static final long serialVersionUID = 1L;
	
	@JsonIgnore
	@OneToMany(mappedBy = "imagePrincipal", cascade = CascadeType.REMOVE)
	private List<Product> productsImage = new ArrayList<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "imageOption", cascade = CascadeType.REMOVE)
	private List<AttributesOptionsProducts> optionsImage = new ArrayList<>();
	
	@JsonIgnore
	@ManyToMany(mappedBy = "gallery", cascade = CascadeType.REMOVE)
	private List<Product> products = new ArrayList<>();
	
	public GalleryProducts() {}

	public GalleryProducts(UUID id, String name, String altDesc, User userUpload) {
		super(id, name, altDesc, userUpload);
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

}
