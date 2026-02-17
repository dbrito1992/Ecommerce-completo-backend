package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.Address;

public interface AddressRepository extends JpaRepository<Address, UUID> {
	@Query("SELECT a FROM Address a WHERE a.user.id = :id")
    List<Address> findByUserAddress(@Param("id") UUID id);
}