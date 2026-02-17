package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.entities.TaxDefaultStoreShipping;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.TaxDefaultStoreShippingRepository;

@Service
public class TaxDefaultStoreShippingService {

	@Autowired
	private TaxDefaultStoreShippingRepository repository;

	public Optional<TaxDefaultStoreShipping> findTax() {
		try {
			Optional<TaxDefaultStoreShipping> obj = repository.findTopByOrderByIdAsc();
			return obj;
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}
	
	public TaxDefaultStoreShipping insertOrUpdate(TaxDefaultStoreShipping obj) {
		try {
			List<TaxDefaultStoreShipping> entity = repository.findAll();
			
			if(entity.size() > 0) {
				for(TaxDefaultStoreShipping x : entity) {
					x.setTaxValue(obj.getTaxValue());
					repository.save(x);
					return x;
				}
				
			}else {
				TaxDefaultStoreShipping entityNew = new TaxDefaultStoreShipping(null, obj.getTaxValue());
				repository.save(entityNew);
				return entityNew;
			}
			
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
		
		return null;
	}

}
