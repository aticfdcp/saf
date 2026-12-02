package com.fdcp.saf.model;

import com.fdcp.saf.base.StatusEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

}
