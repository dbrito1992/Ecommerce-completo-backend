package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.com.nectweb.ecommercenw.enums.UserRole;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_user")
public class User implements UserDetails, Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;

	@Column(unique = true, nullable = false)
	private String email;

	@JsonIgnore
	@Column(nullable = false)
	private String password;

	@Column(nullable = true)
	private LocalDate birthDay;

	@Column(unique = true, nullable = true)
	private String cpfOrCnpj;

	@Column(nullable = false)
	private String firstName;

	@Column(nullable = false)
	private String lastName;

	@Column(unique = true, nullable = true)
	private String phone;

	@Column(nullable = false)
	private Integer userRole;

	@CreationTimestamp
	@Column(updatable = false, name = "created_at")
	private Date createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private Date updatedAt;
	
	@JsonIgnore
	@OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
	private List<Payment> payments = new ArrayList<>();

	@JsonIgnore
	@OneToMany(mappedBy = "seller")
	private List<Product> products = new ArrayList<>();

	@JsonIgnore
	@OneToMany(mappedBy = "user")
	private List<Address> addresses = new ArrayList<>();

	@JsonIgnore
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<Order> orders = new ArrayList<>();

	@JsonIgnore
	@OneToMany(mappedBy = "user")
	private List<ProductFavorite> productFavorites = new ArrayList<>();

	@JsonIgnore
	@OneToMany(mappedBy = "userUpload", cascade = CascadeType.ALL)
	private List<Gallery> galeryproducts = new ArrayList<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "users", cascade = CascadeType.REMOVE)
	private List<Coupon> coupons = new ArrayList<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
	private List<Comments> comments = new ArrayList<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
	private List<Reviews> reviews = new ArrayList<>();

	public User() {
	}

	public User(UUID id, String email, String password, LocalDate birthDay, String cpfOrCnpj, String firstName,
			String lastName, String phone, Integer userRole) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.birthDay = birthDay;
		this.cpfOrCnpj = cpfOrCnpj;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.userRole = userRole;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		if (UserRole.valueOf(this.userRole) == UserRole.ADMIN)
			return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_SELLER"),
					new SimpleGrantedAuthority("ROLE_CLIENT"));
		else if (UserRole.valueOf(this.userRole) == UserRole.SELLER)
			return List.of(new SimpleGrantedAuthority("ROLE_SELLER"), new SimpleGrantedAuthority("ROLE_CLIENT"));
		else
			return List.of(new SimpleGrantedAuthority("ROLE_CLIENT"));
	}

	@Override
	@JsonIgnore
	public String getUsername() {
		return email;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDate getBirthDay() {
		return birthDay;
	}

	public void setBirthDay(LocalDate birthDay) {
		this.birthDay = birthDay;
	}

	public String getCpfOrCnpj() {
		return cpfOrCnpj;
	}

	public void setCpfOrCnpj(String cpfOrCnpj) {
		this.cpfOrCnpj = cpfOrCnpj;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@JsonIgnore
	public UserRole getUserRole() {
		return UserRole.valueOf(userRole);
	}

	public void setUserRole(UserRole userRole) {
		this.userRole = userRole.getCode();
	}

	public List<Gallery> getGaleryproducts() {
		return galeryproducts;
	}

	public void setGaleryproducts(List<Gallery> galeryproducts) {
		this.galeryproducts = galeryproducts;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}
	
	public List<Payment> getPayments() {
		return payments;
	}

	public void setPayments(List<Payment> payments) {
		this.payments = payments;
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

	public String getNameComplete() {
		return firstName + " " + lastName;
	}

	public List<Product> getProducts() {
		return products;
	}

	public List<Address> getAddresses() {
		return addresses;
	}

	public List<ProductFavorite> getProductFavorites() {
		return productFavorites;
	}
	
	public List<Coupon> getCoupons() {
		return coupons;
	}

	public void setCoupons(List<Coupon> coupons) {
		this.coupons = coupons;
	}

	public List<Comments> getComments() {
		return comments;
	}

	public void setComments(List<Comments> comments) {
		this.comments = comments;
	}
	
	public List<Reviews> getReviews() {
		return reviews;
	}

	public void setReviews(List<Reviews> reviews) {
		this.reviews = reviews;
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
		User other = (User) obj;
		return Objects.equals(id, other.id);
	}

}
