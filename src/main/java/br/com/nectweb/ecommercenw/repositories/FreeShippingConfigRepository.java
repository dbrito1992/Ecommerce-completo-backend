package br.com.nectweb.ecommercenw.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.nectweb.ecommercenw.entities.FreeShippingConfig;

public interface FreeShippingConfigRepository extends JpaRepository<FreeShippingConfig, UUID> {
	Optional<FreeShippingConfig> findTopByOrderByIdAsc();
}