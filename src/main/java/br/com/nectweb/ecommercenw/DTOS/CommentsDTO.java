package br.com.nectweb.ecommercenw.DTOS;

import java.io.Serializable;
import java.util.UUID;

public class CommentsDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private UUID id;

	private String comments;
	
	public CommentsDTO() {}

	public CommentsDTO(UUID id, String comments) {
		super();
		this.id = id;
		this.comments = comments;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

}
