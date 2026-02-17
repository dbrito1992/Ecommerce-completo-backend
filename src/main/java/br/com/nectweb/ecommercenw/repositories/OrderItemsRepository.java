package br.com.nectweb.ecommercenw.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.nectweb.ecommercenw.entities.OrderItems;

public interface OrderItemsRepository extends JpaRepository<OrderItems, UUID> {
}