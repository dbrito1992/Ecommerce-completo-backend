package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_attributesProductOptions")
public class AttributesOptionsProducts implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	
	@Column(nullable = false)
	private String nameOptionsReference;
	
	@Column(nullable = true)
	private String nameOptionsNoReference;
	
	@Column(nullable = false)
	private Long quantity;
	
	@ManyToOne
	@JoinColumn(name = "image_option_id")
	private GalleryProducts imageOption;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "attributesProduct_id", nullable = true)
	private AttributesProduct attributesProduct;
	
	@JsonIgnore
	@OneToMany(mappedBy = "attributesOptionsProducts", cascade = CascadeType.REMOVE)
	private List<OrderItems> orderItems = new ArrayList<>();
	
	public AttributesOptionsProducts() {}

	public AttributesOptionsProducts(UUID id, String nameOptionsReference, String nameOptionsNoReference, GalleryProducts imageOption, Long quantity) {
		super();
		this.id = id;
		this.nameOptionsReference = nameOptionsReference;
		this.nameOptionsNoReference = nameOptionsNoReference;
		this.imageOption = imageOption;
		this.quantity = quantity;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNameOptionsReference() {
		return nameOptionsReference;
	}

	public void setNameOptionsReference(String nameOptionsReference) {
		this.nameOptionsReference = nameOptionsReference;
	}

	public String getNameOptionsNoReference() {
		return nameOptionsNoReference;
	}

	public void setNameOptionsNoReference(String nameOptionsNoReference) {
		this.nameOptionsNoReference = nameOptionsNoReference;
	}

	public GalleryProducts getImageOption() {
		return imageOption;
	}

	public void setImageOption(GalleryProducts imageOption) {
		this.imageOption = imageOption;
	}

	public Long getQuantity() {
		return quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public AttributesProduct getAttributesProduct() {
		return attributesProduct;
	}

	public void setAttributesProduct(AttributesProduct attributesProduct) {
		this.attributesProduct = attributesProduct;
	}

	public List<OrderItems> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItems> orderItems) {
		this.orderItems = orderItems;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AttributesOptionsProducts other = (AttributesOptionsProducts) obj;
		return Objects.equals(id, other.id);
	}

}
