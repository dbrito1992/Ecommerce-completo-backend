package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_correios")
public class Correios implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	private String cardPosting;
	private String userName;
	private String codeAccess;
	
	public Correios() {}

	public Correios(UUID id, String cardPosting, String userName, String codeAccess) {
		super();
		this.id = id;
		this.cardPosting = cardPosting;
		this.userName = userName;
		this.codeAccess = codeAccess;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCardPosting() {
		return cardPosting;
	}

	public void setCardPosting(String cardPosting) {
		this.cardPosting = cardPosting;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getCodeAccess() {
		return codeAccess;
	}

	public void setCodeAccess(String codeAccess) {
		this.codeAccess = codeAccess;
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
		Correios other = (Correios) obj;
		return Objects.equals(id, other.id);
	}

}
