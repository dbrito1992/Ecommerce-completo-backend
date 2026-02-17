package br.com.nectweb.ecommercenw.DTOS;

import java.math.BigDecimal;

public class ItemsInfinitePayDataRequestDTO {

	private Integer quantity;
	private BigDecimal price;
	private String description;

	public ItemsInfinitePayDataRequestDTO() {
	}

	public ItemsInfinitePayDataRequestDTO(Integer quantity, BigDecimal price, String description) {
		super();
		this.quantity = quantity;
		this.price = price;
		this.description = description;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
