package br.com.nectweb.ecommercenw.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.entities.InterestFreeInstallments;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.InterestFreeInstallmentsRepository;

@Service
public class InterestFreeInstallmentsService {

	@Autowired
	private InterestFreeInstallmentsRepository repository;

	public List<InterestFreeInstallments> findAll() {
		return repository.findAll();
	}

	public InterestFreeInstallments update(UUID id, InterestFreeInstallments obj) {

		InterestFreeInstallments ifiStmt = repository.findById(id)
				.orElseThrow(() -> new DBExceptions("Algo deu Errado"));

		try {
			InterestFreeInstallments entity = ifiStmt;
			entity.setInterestFreeInstallments(obj.getInterestFreeInstallments());
			entity.setStatus(obj.getStatus());

			entity = repository.save(entity);

			return entity;
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}

	}

}
