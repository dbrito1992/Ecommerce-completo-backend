package br.com.nectweb.ecommercenw.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.nectweb.ecommercenw.entities.AttributesProductsAvailables;

public interface AttributesProductsAvailableRepository extends JpaRepository<AttributesProductsAvailables, UUID> {
}