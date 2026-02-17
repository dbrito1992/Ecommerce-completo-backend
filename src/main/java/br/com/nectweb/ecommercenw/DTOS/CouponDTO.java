package br.com.nectweb.ecommercenw.DTOS;

import java.io.Serializable;
import java.util.UUID;

public class CouponDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private UUID id;
    private String code;
    
    public CouponDTO() {}

	public CouponDTO(UUID id, String code) {
		super();
		this.id = id;
		this.code = code;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

}
