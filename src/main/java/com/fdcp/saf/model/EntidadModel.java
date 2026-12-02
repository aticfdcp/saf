package com.fdcp.saf.model;

import com.fdcp.saf.base.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "entidad")
public class EntidadModel extends BaseEntity{
	
	@Column(name="nombre")
    private String nombre;
	
	@Column(name="token")
    private String token;
	
	@ManyToOne
	@JoinColumn(name = "id_tramite")
	private TramiteModel tramite;
	
}
