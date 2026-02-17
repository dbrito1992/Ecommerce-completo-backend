package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.DTOS.DiscountProductCategorieDTO;
import br.com.nectweb.ecommercenw.DTOS.ProductDTO;
import br.com.nectweb.ecommercenw.entities.Product;

public interface ProductInterface {

	public Product updateData(Product prod, Product obj);
	public ProductDTO convertDeleteDto(Product obj);
	public Product updateProductsPerCategpryData(Product prod, DiscountProductCategorieDTO obj);
	public String generateSku();
}
