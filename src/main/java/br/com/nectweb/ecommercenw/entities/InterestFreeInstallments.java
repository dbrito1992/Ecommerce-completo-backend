package br.com.nectweb.ecommercenw.entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.com.nectweb.ecommercenw.enums.StatusInterestFreeInstallmentsEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_interest_free_installments")
public class InterestFreeInstallments implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	
	@Column(name = "interest_free_installments")
	private Long interestFreeInstallments;
	
	@JsonIgnore
	@OneToMany(mappedBy = "freeInstallments")
	private List<Product> product = new ArrayList<>();
	
	@Column(nullable = false)
	private Integer status;
	
	@JsonIgnore
	@CreationTimestamp
	@Column(updatable = false, name = "created_at")
	private Date createdAt;
	
	@JsonIgnore
	@UpdateTimestamp
	@Column(name = "updated_at")
	private Date updatedAt;
	
	public InterestFreeInstallments() {}

	public InterestFreeInstallments(UUID id, Long interestFreeInstallments, Integer status) {
		super();
		this.id = id;
		this.interestFreeInstallments = interestFreeInstallments;
		this.status = status;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Long getInterestFreeInstallments() {
		return interestFreeInstallments;
	}

	public void setInterestFreeInstallments(Long interestFreeInstallments) {
		this.interestFreeInstallments = interestFreeInstallments;
	}
	
	public StatusInterestFreeInstallmentsEnum getStatus() {
		return StatusInterestFreeInstallmentsEnum.valueOf(status);
	}

	public void setStatus(StatusInterestFreeInstallmentsEnum status) {
		this.status = status.getCode();
	}
	
	public String getStatusIFIDescription() {
		return StatusInterestFreeInstallmentsEnum.valueOf(status).getDescription();
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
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
		InterestFreeInstallments other = (InterestFreeInstallments) obj;
		return Objects.equals(id, other.id);
	}

}
