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
@Table(name = "resolucion")
public class ResolucionModel extends BaseEntity{
	
	@Column(name="numero")
    private String numero;
	
	@Column(name="gestion")
    private int gestion;
	
	@Column(name="prefijo")
    private String prefijo;
	
	@Column(name="hoja")
    private int hoja;
		
	@Column(name="token")
    private String token;
	
	@Column(name="descripcion", columnDefinition = "LONGTEXT")
    private String descripcion;
	
	@Column(name="descriptor", columnDefinition = "LONGTEXT")
    private String descriptor;
	
	
	@ManyToOne
	@JoinColumn(name = "id_entidad")
	private EntidadModel entidad;
		
}
