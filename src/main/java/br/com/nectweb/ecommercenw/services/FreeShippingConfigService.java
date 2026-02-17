package br.com.nectweb.ecommercenw.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.entities.FreeShippingConfig;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.FreeShippingConfigRepository;

@Service
public class FreeShippingConfigService {

	@Autowired
	private FreeShippingConfigRepository repository;

	public List<FreeShippingConfig> findAll() {
		try {
			List<FreeShippingConfig> obj = repository.findAll();
			return obj;
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}
	
	public FreeShippingConfig insertOrUpdate(FreeShippingConfig obj) {
		try {
			List<FreeShippingConfig> configs = repository.findAll();
			
			if(configs.size() > 0) {
				for(FreeShippingConfig x : configs) {
					x.setFreeShippingEnabled(obj.isFreeShippingEnabled());
					x.setMinimumOrderValue(obj.getMinimumOrderValue());
					repository.save(x);
					return x;
				}
			}else {
				FreeShippingConfig entityNew = new FreeShippingConfig(null, obj.isFreeShippingEnabled(), obj.getMinimumOrderValue());
				repository.save(entityNew);
				return entityNew;
			}
			
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
		
		return null;
	}

}
