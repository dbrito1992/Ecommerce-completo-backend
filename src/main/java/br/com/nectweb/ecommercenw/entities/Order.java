package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import br.com.nectweb.ecommercenw.enums.StatusOrders;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_orders")
public class Order implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	private Integer statusOrder;

	@OneToOne
	@JoinColumn(name = "shipping_id")
	private ShippingTax shippingTax;

	@OneToMany(mappedBy = "order", cascade = CascadeType.REMOVE)
	private Set<OrderItems> orderitems = new HashSet<>();

	@Column(name = "created_at")
	@CreationTimestamp
	private Date createdAt;

	@Column(name = "updated_at")
	@UpdateTimestamp
	private Date updatedAt;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "coupon_id")
	private Coupon coupon;
	
	@OneToOne(mappedBy = "order", cascade = CascadeType.REMOVE)
	private Payment payment;

	public Order() {
	}

	public Order(UUID id, Integer statusOrder, User user, ShippingTax shippingTax) {
		super();
		this.id = id;
		this.statusOrder = statusOrder;
		this.user = user;
		this.shippingTax = shippingTax;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public StatusOrders getStatusOrder() {
		return StatusOrders.valueOf(statusOrder);
	}

	public void setStatusOrder(StatusOrders statusOrder) {
		this.statusOrder = statusOrder.getCode();
	}
	
	public String getStatusOrdersDescription() {
		return StatusOrders.valueOf(this.statusOrder).getDescription();
	}

	public Set<OrderItems> getOrderitems() {
		return orderitems;
	}

	public void setOrderitems(Set<OrderItems> orderitems) {
		this.orderitems = orderitems;
	}
	
	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Double getTotalPrice() {
		Double total = 0.0;
	    
	    if (!this.orderitems.isEmpty()) {
	        for (OrderItems x : this.orderitems) {
	            total += x.getSubTotal();
	        }
	    }
	    if (this.shippingTax != null) {
	        total += this.shippingTax.getShippingTax();
	    }
	    
	    if(coupon != null) {
	    	total = total - (total * coupon.getDiscount() / 100);
	    }
	    
	    return new BigDecimal(total).setScale(2, RoundingMode.HALF_UP).doubleValue();
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public ShippingTax getShippingTax() {
		return shippingTax;
	}

	public void setShippingTax(ShippingTax shippingTax) {
		this.shippingTax = shippingTax;
	}

	public Coupon getCoupon() {
		return coupon;
	}

	public void setCoupon(Coupon coupon) {
		this.coupon = coupon;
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
		Order other = (Order) obj;
		return Objects.equals(id, other.id);
	}

}
