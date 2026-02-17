package br.com.nectweb.ecommercenw.DTOS;

import java.io.Serializable;
import java.util.UUID;

public class CorreiosDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private UUID id;
	private String cardPosting;
	private String userName;
	private String codeAccess;
	
	public CorreiosDTO() {}

	public CorreiosDTO(UUID id, String cardPosting, String userName, String codeAccess) {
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

}
