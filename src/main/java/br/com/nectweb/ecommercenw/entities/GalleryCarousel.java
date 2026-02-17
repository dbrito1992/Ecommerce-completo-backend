package br.com.nectweb.ecommercenw.entities;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonTypeName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_gallery_carousel_ids")
@JsonTypeName("gallerycarousel")
public class GalleryCarousel extends Gallery {
	private static final long serialVersionUID = 1L;
	
	@Column(nullable = true)
	private Double priceProdcut;
	
	@Column(nullable = true)
	private String linkProduct;
	
	@Column(length = 40)
	private String msg;
	
	public GalleryCarousel() {}

	public GalleryCarousel(UUID id, String name, String altDesc, User userUpload) {
		super(id, name, altDesc, userUpload);
	}

	public Double getPriceProdcut() {
		return priceProdcut;
	}

	public void setPriceProdcut(Double priceProdcut) {
		this.priceProdcut = priceProdcut;
	}

	public String getLinkProduct() {
		return linkProduct;
	}

	public void setLinkProduct(String linkProduct) {
		this.linkProduct = linkProduct;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
}
