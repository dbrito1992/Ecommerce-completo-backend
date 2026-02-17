package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.text.Normalizer;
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
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_category")
public class Category implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private String urlCategoryFrienly;

    @JsonIgnore
    @ManyToMany(mappedBy = "categories", cascade = CascadeType.REMOVE)
    List<Product> products = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Category parentCategory;

    @OneToMany(mappedBy = "parentCategory", cascade = CascadeType.REMOVE)
    private List<Category> subcategories = new ArrayList<>();
    
    @JsonIgnore
	@ManyToMany(mappedBy = "categories", cascade = CascadeType.REMOVE)
	private List<Coupon> coupons = new ArrayList<>();

    public Category() {
    }

    public Category(UUID id, String name) {
        this.id = id;
        this.setName(name);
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
        this.urlCategoryFrienly = this.getUrlCategory(); // Atualiza a URL amigável automaticamente
    }

    public String getUrlCategoryFrienly() {
        return urlCategoryFrienly;
    }

    public void setUrlCategoryFrienly(String urlCategoryFrienly) {
        this.urlCategoryFrienly = urlCategoryFrienly;
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Category> getSubcategories() {
        return subcategories;
    }
    
    @JsonIgnore
    public Category getParentCategory() {
        return parentCategory;
    }

	public void setParentCategory(Category parentCategory) {
        this.parentCategory = parentCategory;
    }

    public List<Coupon> getCoupons() {
		return coupons;
	}

	public void setCoupons(List<Coupon> coupons) {
		this.coupons = coupons;
	}

	public String getUrlCategory() {
        String str = Normalizer.normalize(this.name, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
        str = str.replaceAll(" ", "-").toLowerCase();
        return str;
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
        Category other = (Category) obj;
        return Objects.equals(id, other.id);
    }
}
