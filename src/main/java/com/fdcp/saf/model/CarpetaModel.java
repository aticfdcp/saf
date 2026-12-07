package com.fdcp.saf.model;

import java.util.ArrayList;
import java.util.List;

import com.fdcp.saf.base.StatusEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "carpeta")
public class CarpetaModel extends StatusEntity{
	
	@Column(name="tipo")
    private String tipo;
	
	@Column(name="detalle")
    private String detalle;

	@Column(name="token")
    private String token;
	
	@ManyToOne()
    @JoinColumn(name = "id_entidad", nullable = false)
    private EntidadModel entidad;
	
	@ManyToOne()
    @JoinColumn(name = "id_tramite", nullable = false)
    private TramiteModel tramite;
	
	@ManyToOne()
    @JoinColumn(name = "id_root")
    private TramiteModel root;
}
