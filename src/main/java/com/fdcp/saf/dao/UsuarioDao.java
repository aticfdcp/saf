package com.fdcp.saf.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fdcp.saf.model.UsuarioModel;

public interface UsuarioDao extends JpaRepository<UsuarioModel,Long>{
	
	@Query(value = "select * from usuario where correo=? and estado=true",nativeQuery=true)
	Optional<UsuarioModel> getUsuario(String corre);
	
	@Query(value = "select * from usuario where correo=? and pass=? and estado=true",nativeQuery=true)
	Optional<UsuarioModel> getLogin(String correo, String password);

}
