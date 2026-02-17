package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.com.nectweb.ecommercenw.enums.StatusInterestFreeInstallmentsEnum;
import br.com.nectweb.ecommercenw.enums.StatusProducts;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_product")
public class Product implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;

	@Column(nullable = false, unique = true)
	private String name;

	@Column(nullable = true)
	private String description;

	@Column(nullable = true)
	private Double price;

	@Column(nullable = false)
	private Double discount;

	@Column(nullable = true)
	private Long quantity;
	
	@Column(nullable = false)
	private String sku;

	@Column(nullable = true)
	private Integer status;

	@CreationTimestamp
	@Column(updatable = false, name = "created_at")
	private Date createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private Date updatedAt;

	@ManyToMany
	@JoinTable(name = "tb_Category_product", joinColumns = @JoinColumn(name = "product_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
	private List<Category> categories = new ArrayList<>();

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "seller_id")
	private User seller;
	
	@ManyToOne
	@JoinColumn(name = "image_id")
	private GalleryProducts imagePrincipal;

	@ManyToMany
	@JoinTable(name = "tb_gallery_products", joinColumns = @JoinColumn(name = "product_id"), inverseJoinColumns = @JoinColumn(name = "image_id"))
	private List<GalleryProducts> gallery = new ArrayList<>();

	@Column(nullable = true, unique = true)
	private String urlProductFrienly;

	@JsonIgnore
	@OneToMany(mappedBy = "productOrder", cascade = CascadeType.REMOVE)
	private Set<OrderItems> orderItems = new HashSet<>();

	@JsonIgnore
	@OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE)
	private List<ProductFavorite> productFavorites = new ArrayList<>();

	@ManyToOne
	@JoinColumn(name = "InterestFreeInstallments_id")
	private InterestFreeInstallments freeInstallments;

	@OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE)
	private List<AttributesProduct> attributesProducts = new ArrayList<>();
	
	@JsonIgnore
	@ManyToMany(mappedBy = "products", cascade = CascadeType.REMOVE)
	private List<Coupon> coupons = new ArrayList<>();
	
	@ManyToMany(mappedBy = "product", cascade = CascadeType.REMOVE)
	private List<Comments> comments = new ArrayList<>();
	
	@ManyToMany(mappedBy = "product", cascade = CascadeType.REMOVE)
	private List<Reviews> reviews = new ArrayList<>();

	public Product() {
	}

	public Product(UUID id, String name, String description, Double price, Double discount, Long quantity, User seller,
			GalleryProducts imagePrincipal, Integer status, String sku) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.discount = discount;
		this.quantity = quantity;
		this.seller = seller;
		this.imagePrincipal = imagePrincipal;
		this.status = status;
		this.sku = sku;
		this.urlProductFrienly = this.getUrlProducts();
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		if (price == null) {
			return 0.0;
		}
		double value = price - (price * discount / 100);
		
		return new BigDecimal(value)
        .setScale(2, RoundingMode.HALF_UP)
        .doubleValue();
	}

	public Double getOldPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public InterestFreeInstallments getFreeInstallments() {
		return freeInstallments;
	}

	public double getFreeInstallmentsValue() {
		if (freeInstallments != null && freeInstallments.getInterestFreeInstallments() > 1
				&& freeInstallments.getStatus().equals(StatusInterestFreeInstallmentsEnum.INPROGRESSING)) {
			double priceFreeInstallments = price / freeInstallments.getInterestFreeInstallments();
			priceFreeInstallments = Double
					.parseDouble(new BigDecimal(priceFreeInstallments).setScale(2, RoundingMode.HALF_UP).toString());
			return priceFreeInstallments;
		}

		return 0.0;
	}

	public void setFreeInstallments(InterestFreeInstallments freeInstallments) {
		this.freeInstallments = freeInstallments;
	}

	public Double getDiscount() {
		return discount;
	}

	public Long getQuantity() {
		if (attributesProducts.size() > 0) {
			Long suma = 0L;
			for (AttributesProduct x : attributesProducts) {
				for (AttributesOptionsProducts y : x.getOptions()) {
					suma += y.getQuantity();
				}
			}
			return suma;
		}
		return quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public GalleryProducts getImagePrincipal() {
		return imagePrincipal;
	}

	public void setImagePrincipal(GalleryProducts imagePrincipal) {
		this.imagePrincipal = imagePrincipal;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public User getSeller() {
		return seller;
	}

	public void setSeller(User seller) {
		this.seller = seller;
	}

	public StatusProducts getStatus() {
		if (this.status == null) {
			return StatusProducts.INSTOCK;
		}
		return StatusProducts.valueOf(this.status);
	}

	public void setStatus(StatusProducts status) {
		this.status = status.getCode();
	}
	
	public String getStatusProdctsDescription() {
		return StatusProducts.valueOf(this.status).getDescription();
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

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public List<GalleryProducts> getGaleryProducts() {
		return gallery;
	}

	public void setGaleryProducts(List<GalleryProducts> gallery) {
		this.gallery = gallery;
	}

	public String getUrlProducts() {
		if (this.name == null) {
			return "";
		}
		String str = Normalizer.normalize(this.name, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
		str = str.replaceAll(" ", "-").toLowerCase();
		return str;
	}

	public Set<OrderItems> getOrderItems() {
		return orderItems;
	}

	public List<AttributesProduct> getAttributesProducts() {
		return attributesProducts;
	}

	public void setAttributesProducts(List<AttributesProduct> attributesProducts) {
		this.attributesProducts = attributesProducts;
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
	
	public double getMediaReviews() {
		
		if(reviews.size() > 0) {
			double sum = 0.0;
			for(Reviews x : reviews) {
				sum += x.getStars();
			}
			return sum / reviews.size();
		}
		
		return 0.0;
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
		Product other = (Product) obj;
		return Objects.equals(id, other.id);
	}
}
