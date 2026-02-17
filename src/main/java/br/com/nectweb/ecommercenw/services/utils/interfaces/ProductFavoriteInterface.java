package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.DTOS.ProductFavoriteDTO;
import br.com.nectweb.ecommercenw.entities.ProductFavorite;

public interface ProductFavoriteInterface {

	public ProductFavoriteDTO convertDTO(ProductFavorite obj);
}
