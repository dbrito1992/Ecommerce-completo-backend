package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.com.nectweb.ecommercenw.enums.ShippingTaxEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_shipping")
public class ShippingTax implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	
	private String name;
	
	private double shippingTax;
	
	private Integer shipping;
	
	@JsonIgnore
	@OneToOne(mappedBy = "shippingTax", cascade = CascadeType.REMOVE)
	private Order order;
	
	public ShippingTax() {}

	public ShippingTax(UUID id, Integer shipping, Order order, double shippingTax) {
		super();
		this.id = id;
		this.shipping = shipping;
		this.order = order;
		this.shippingTax = shippingTax;
		this.name = this.getShipping().getDescription();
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

	public ShippingTaxEnum getShipping() {
		return ShippingTaxEnum.valueOf(shipping);
	}

	public void setShipping(ShippingTaxEnum shipping) {
		this.shipping = shipping.getCode();
	}
	

	public double getShippingTax() {
		return shippingTax;
	}

	public void setShippingTax(double shippingTax) {
		this.shippingTax = shippingTax;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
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
		ShippingTax other = (ShippingTax) obj;
		return Objects.equals(id, other.id);
	}
}
