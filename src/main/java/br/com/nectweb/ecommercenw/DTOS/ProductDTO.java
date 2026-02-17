package br.com.nectweb.ecommercenw.DTOS;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.Gallery;
import br.com.nectweb.ecommercenw.enums.StatusProducts;

public class ProductDTO {

	private UUID id;
	private String name;
	private String description;
	private Double price;
	private Double discount;
	private Long quantity;
	private String imagePrincipal;
	private Integer status;
	private List<Category> categories = new ArrayList<>();
	private List<Gallery> gallery = new ArrayList<>();
	
	public ProductDTO() {}

	public ProductDTO(UUID id, String name, String description, Double price, Double discount, Long quantity,
			String imagePrincipal, Integer status) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.discount = discount;
		this.quantity = quantity;
		this.imagePrincipal = imagePrincipal;
		this.status = status;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Long getQuantity() {
		return quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public String getImagePrincipal() {
		return imagePrincipal;
	}

	public void setImagePrincipal(String imagePrincipal) {
		this.imagePrincipal = imagePrincipal;
	}

	public StatusProducts getStatus() {
		if (this.status == null) {
			return StatusProducts.INSTOCK;
		}
        return StatusProducts.valueOf(this.status);
    }

	 public void setStatus(StatusProducts status) {
	        this.status = status.getCode();
	 }

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public List<Gallery> getGaleryProducts() {
		return gallery;
	}

	public void setGaleryProducts(List<Gallery> gallery) {
		this.gallery = gallery;
	}

	

}
