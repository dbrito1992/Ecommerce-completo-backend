package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.nectweb.ecommercenw.entities.InterestFreeInstallments;

public interface InterestFreeInstallmentsRepository extends JpaRepository<InterestFreeInstallments, UUID> {
	@Query("SELECT i FROM InterestFreeInstallments i ORDER BY i.id ASC")
	List<InterestFreeInstallments> findFirst(Pageable pageable);
}