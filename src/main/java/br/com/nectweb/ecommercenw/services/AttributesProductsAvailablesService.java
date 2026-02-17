package br.com.nectweb.ecommercenw.services;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.AttributesProductsAvailablesDTO;
import br.com.nectweb.ecommercenw.entities.AttributesProductsAvailables;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.repositories.AttributesProductsAvailableRepository;

@Service
public class AttributesProductsAvailablesService {

	@Autowired
	private AttributesProductsAvailableRepository repository;

	public Page<AttributesProductsAvailables> findAll(int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "name"));
		return repository.findAll(pageable);
	}

	public AttributesProductsAvailables findById(UUID id) {
		Optional<AttributesProductsAvailables> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException("Atributo não encontrado"));
	}

	public AttributesProductsAvailables insert(AttributesProductsAvailables obj) {
		try {
			AttributesProductsAvailables entity = new AttributesProductsAvailables(null, obj.getName());
			entity.setOptions(obj.getOptions() != null ? obj.getOptions() : new ArrayList<>());

			obj = repository.save(entity);

			return obj;
		} catch (DataIntegrityViolationException e) {
			throw new DBExceptions("Os dados não são válidos ou já existe!");
		} catch (Exception e) {
			e.printStackTrace();
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}

	public AttributesProductsAvailablesDTO delete(UUID id) {

		AttributesProductsAvailables entity = repository.findById(id)
				.orElseThrow(() -> new DBExceptions("Atributo não existe!"));

		try {
			
			repository.delete(entity);
			AttributesProductsAvailablesDTO objDto = new AttributesProductsAvailablesDTO(entity.getId(), entity.getName());
			return objDto;
		}catch (Exception e) {
			e.printStackTrace();
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}

}
