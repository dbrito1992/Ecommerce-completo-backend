package br.com.nectweb.ecommercenw.services.utils.interfaces;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.DiscountProductCategorieDTO;
import br.com.nectweb.ecommercenw.DTOS.ProductDTO;
import br.com.nectweb.ecommercenw.entities.Product;

@Service
public class ProductUtils implements ProductInterface {

	@Override
	public Product updateData(Product prod, Product obj) {
		prod.setDiscount(obj.getDiscount());
		prod.setPrice(obj.getPrice());
		prod.setQuantity(obj.getQuantity());
		prod.setAttributesProducts(obj.getAttributesProducts());
		return prod;
	}
	
	@Override
	public Product updateProductsPerCategpryData(Product prod, DiscountProductCategorieDTO obj) {
		prod.setDiscount(obj.discount());
		return prod;
	}
	
	@Override
	public ProductDTO convertDeleteDto(Product obj) {
		ProductDTO prod = new ProductDTO();
		prod.setId(obj.getId());
		prod.setName(obj.getName());
		return prod;
	}
	
	@Override
	public String generateSku() {
		String prefix = "prod";

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        String randomLetters = generateRandomLetters(3);

        return prefix.toUpperCase() + "-" + timestamp + randomLetters;
    }
	
	private String generateRandomLetters(int length) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(alphabet.length());
            sb.append(alphabet.charAt(index));
        }

        return sb.toString();
    }
}
