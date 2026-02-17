package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_orders_items")
public class OrderItems implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	private Integer quantity;
	private Double subTotal;

	@ManyToOne
	@JoinColumn(name = "product_id", nullable = false)
	private Product productOrder;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "order_id")
	private Order order;
	
	@ManyToOne
	@JoinColumn(name = "attributesOptionsProducts_id", nullable = true)
	private AttributesOptionsProducts attributesOptionsProducts;

	public OrderItems() {
	}

	public OrderItems(UUID id, Integer quantity, Order order, Product productOrder) {
		super();
		this.id = id;
		this.quantity = quantity;
		this.order = order;
		this.productOrder = productOrder;
		this.subTotal = this.getSubTotal();
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Product getProductOrder() {
		return productOrder;
	}

	public void setProductOrder(Product productOrder) {
		this.productOrder = productOrder;
	}

	public Integer getQuantity() {
		if (quantity == null) {
	        return 0; 
	    }
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getSubTotal() {
        if (quantity == null || productOrder == null || productOrder.getPrice() == null) {
            return 0.0;
        }
        this.subTotal = productOrder.getPrice() * quantity.doubleValue();
        return subTotal;
    }

    public void setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
    }

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public AttributesOptionsProducts getAttributesOptionsProducts() {
		return attributesOptionsProducts;
	}

	public void setAttributesOptionsProducts(AttributesOptionsProducts attributesOptionsProducts) {
		this.attributesOptionsProducts = attributesOptionsProducts;
	}

	@Override
	public int hashCode() {
		return Objects.hash(productOrder);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OrderItems other = (OrderItems) obj;
		return Objects.equals(productOrder, other.productOrder);
	}

	

}
