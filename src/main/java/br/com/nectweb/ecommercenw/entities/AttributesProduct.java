package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_attributesProduct")
public class AttributesProduct implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	
	@OneToMany(mappedBy = "attributesProduct", cascade = CascadeType.ALL)
	private List<AttributesOptionsProducts> options = new ArrayList<>();
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "product_id", nullable = true)
	private Product product;
	
	public AttributesProduct() {}

	public AttributesProduct(UUID id) {
		super();
		this.id = id;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public List<AttributesOptionsProducts> getOptions() {
		return options;
	}

	public void setOptions(List<AttributesOptionsProducts> options) {
		this.options = options;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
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
		AttributesProduct other = (AttributesProduct) obj;
		return Objects.equals(id, other.id);
	}
	
}
