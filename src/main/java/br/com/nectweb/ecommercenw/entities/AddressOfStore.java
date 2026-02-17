package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_address_of_store")
public class AddressOfStore implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	@Column(nullable = false)
	private String city;
	@Column(nullable = false)
	private String neighborhood;
	@Column(nullable = false)
	private String street;
	@Column(nullable = false)
	private String num;
	@Column(nullable = false)
	private String country;
	@Column(nullable = false)
	private String cep;
	
	public AddressOfStore() {}

	public AddressOfStore(UUID id, String city, String neighborhood, String street, String num, String country, String cep) {
		super();
		this.id = id;
		this.city = city;
		this.neighborhood = neighborhood;
		this.street = street;
		this.num = num;
		this.country = country;
		this.cep = cep;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getNeighborhood() {
		return neighborhood;
	}

	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AddressOfStore other = (AddressOfStore) obj;
		return Objects.equals(id, other.id);
	}

}
