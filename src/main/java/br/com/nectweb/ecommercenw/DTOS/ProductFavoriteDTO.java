package br.com.nectweb.ecommercenw.DTOS;

import java.io.Serializable;
import java.util.UUID;

import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.User;

public class ProductFavoriteDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private UUID id;
	private User user;
	private Product product;

	public ProductFavoriteDTO() {
	}

	public ProductFavoriteDTO(UUID id, User user, Product product) {
		super();
		this.id = id;
		this.user = user;
		this.product = product;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}
	
}
