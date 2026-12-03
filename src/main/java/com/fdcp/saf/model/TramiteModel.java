package com.fdcp.saf.model;

import java.util.ArrayList;
import java.util.List;

import com.fdcp.saf.base.StatusEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@Table(name = "tramite")
public class TramiteModel extends StatusEntity{
	
	@Column(name="tipo")
    private String tipo;
	
	@Column(name="token")
    private String token;
	
	@ManyToOne
	@JoinColumn(name = "id_entidad", nullable = false)
	private EntidadModel entidad;
	
	// Trámite superior
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tramite_padre")
    private TramiteModel tramitePadre;
    
 // Trámites dependientes
    @OneToMany(mappedBy = "tramitePadre")
    private List<TramiteModel> subtramites = new ArrayList<>();

}
