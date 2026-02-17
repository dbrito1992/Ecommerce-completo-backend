package br.com.nectweb.ecommercenw.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.nectweb.ecommercenw.entities.AttributesOptionsProducts;

public interface AttributesOptionsProductsRepository extends JpaRepository<AttributesOptionsProducts, UUID> {
}