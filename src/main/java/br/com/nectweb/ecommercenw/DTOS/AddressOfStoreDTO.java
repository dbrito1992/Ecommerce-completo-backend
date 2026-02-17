package br.com.nectweb.ecommercenw.DTOS;

import java.io.Serializable;
import java.util.UUID;

public class AddressOfStoreDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private UUID id;
	private String city;
	private String neighborhood;
	private String street;
	private String num;
	private String country;
	private String cep;
	
	public AddressOfStoreDTO() {}

	public AddressOfStoreDTO(UUID id, String city, String neighborhood, String street, String num, String country, String cep) {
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
	
}
