package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_coupon")
public class Coupon implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	@Column(nullable = false, unique = true)
	private String code;
	private Double discount;
	private LocalDate validaty;
	private Long maxUsed;

	@ManyToMany
	@JoinTable(name = "tb_coupon_user", joinColumns = @JoinColumn(name = "coupons_id"), inverseJoinColumns = @JoinColumn(name = "users_id"))
	private List<User> users = new ArrayList<>();

	@ManyToMany
	@JoinTable(name = "tb_coupon_category", joinColumns = @JoinColumn(name = "coupons_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
	private List<Category> categories = new ArrayList<>();

	@ManyToMany
	@JoinTable(name = "tb_coupon_product", joinColumns = @JoinColumn(name = "coupons_id"), inverseJoinColumns = @JoinColumn(name = "product_id"))
	private List<Product> products = new ArrayList<>();

	@JsonIgnore
	@OneToMany(mappedBy = "coupon")
	private List<Order> orders = new ArrayList<>();

	@Column(name = "created_at")
	@CreationTimestamp
	private Date createdAt;

	@Column(name = "updated_at")
	@UpdateTimestamp
	private Date updatedAt;

	public Coupon() {
	}

	public Coupon(UUID id, String code, Double discount, LocalDate validaty, Long maxUsed) {
		super();
		this.id = id;
		this.code = code;
		this.discount = discount;
		this.validaty = validaty;
		this.maxUsed = maxUsed;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public LocalDate getValidaty() {
		return validaty;
	}

	public void setValidaty(LocalDate validaty) {
		this.validaty = validaty;
	}

	public Long getMaxUsed() {
		return maxUsed;
	}

	public void setMaxUsed(Long maxUsed) {
		this.maxUsed = maxUsed;
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	@JsonIgnore
	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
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

}
