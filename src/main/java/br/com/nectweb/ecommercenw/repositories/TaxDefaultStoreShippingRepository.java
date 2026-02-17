package br.com.nectweb.ecommercenw.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.nectweb.ecommercenw.entities.TaxDefaultStoreShipping;

public interface TaxDefaultStoreShippingRepository extends JpaRepository<TaxDefaultStoreShipping, UUID> {
	Optional<TaxDefaultStoreShipping> findTopByOrderByIdAsc();
}