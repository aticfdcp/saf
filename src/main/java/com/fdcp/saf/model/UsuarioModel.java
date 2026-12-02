package com.fdcp.saf.model;

import com.fdcp.saf.base.StatusEntity;
import com.fdcp.saf.enums.Rol;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "usuario")
public class UsuarioModel extends StatusEntity{
	
	@Column(name="nombre")
    private String nombre;
	
	@Column(name="correo")
    private String correo;
	
	@Column(name="pass")
    private String pass;
	
	@Column(name="token")
    private String token;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull
    private Rol rol;

}
