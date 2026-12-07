package com.fdcp.saf.model;

import java.util.ArrayList;
import java.util.List;

import com.fdcp.saf.base.BaseEntity;
import com.fdcp.saf.enums.Estado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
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
public class EntidadModel extends BaseEntity {

	@Column(name = "nombre")
	private String nombre;

	@Column(name = "sigla")
	private String sigla;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@NotNull
	private Estado tipo;

	@Column(name = "token")
	private String token;

}
