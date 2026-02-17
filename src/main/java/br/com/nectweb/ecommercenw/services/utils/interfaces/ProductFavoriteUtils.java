package br.com.nectweb.ecommercenw.services.utils.interfaces;

import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.ProductFavoriteDTO;
import br.com.nectweb.ecommercenw.entities.ProductFavorite;

@Service
public class ProductFavoriteUtils implements ProductFavoriteInterface {

	@Override
	public ProductFavoriteDTO convertDTO(ProductFavorite obj) {
		ProductFavoriteDTO entity = new ProductFavoriteDTO();
		entity.setId(obj.getId());
		entity.setProduct(obj.getProduct());
		entity.setUser(obj.getUser());
		return entity;
	}

}
