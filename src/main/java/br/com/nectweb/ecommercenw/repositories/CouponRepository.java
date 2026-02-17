package br.com.nectweb.ecommercenw.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.nectweb.ecommercenw.entities.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, UUID> {
	
	@Query("SELECT c FROM Coupon c JOIN c.users u WHERE u.id = :id")
	List<Coupon> findByCouponClientId(@Param("id") UUID id);
}