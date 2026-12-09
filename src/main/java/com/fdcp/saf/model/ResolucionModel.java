package com.fdcp.saf.model;

import com.fdcp.saf.base.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "resolucion", uniqueConstraints = {
		@UniqueConstraint(name = "numero_gestion", columnNames = { "numero", "gestion" }) })

public class ResolucionModel extends BaseEntity {

	@Column(name = "archivo")
	private String archivo;

	@Column(name = "fecha")
	private String fecha;

	@Column(name = "numero")
	private String numero;

	@Column(name = "gestion")
	private int gestion;

	@Column(name = "prefijo")
	private String prefijo;

	@Column(name = "hoja")
	private int hoja;

	@Column(name = "token")
	private String token;

	@Column(name = "descripcion", columnDefinition = "LONGTEXT")
	private String descripcion;

	@Column(name = "descriptor", columnDefinition = "LONGTEXT")
	private String descriptor;

	@Column(name = "detalle", columnDefinition = "LONGTEXT")
	private String detalle;

	@Column(name = "fisico", columnDefinition = "LONGTEXT")
	private String fisico;

	@ManyToOne
	@JoinColumn(name = "id_entidad", nullable = false)
	private EntidadModel entidad;

	@ManyToOne
	@JoinColumn(name = "id_carpeta", nullable = false)
	private CarpetaModel carpeta;

}
