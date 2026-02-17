package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_free_shipping_config")
public class FreeShippingConfig implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	@Column(nullable = false)
	private boolean freeShippingEnabled;
	@Column(nullable = false)
	private BigDecimal minimumOrderValue;

	public FreeShippingConfig() {}

	public FreeShippingConfig(UUID id, boolean freeShippingEnabled, BigDecimal minimumOrderValue) {
		super();
		this.id = id;
		this.freeShippingEnabled = freeShippingEnabled;
		this.minimumOrderValue = minimumOrderValue;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public boolean isFreeShippingEnabled() {
		return freeShippingEnabled;
	}

	public void setFreeShippingEnabled(boolean freeShippingEnabled) {
		this.freeShippingEnabled = freeShippingEnabled;
	}

	public BigDecimal getMinimumOrderValue() {
		return minimumOrderValue;
	}

	public void setMinimumOrderValue(BigDecimal minimumOrderValue) {
		this.minimumOrderValue = minimumOrderValue;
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
		FreeShippingConfig other = (FreeShippingConfig) obj;
		return Objects.equals(id, other.id);
	}
}
