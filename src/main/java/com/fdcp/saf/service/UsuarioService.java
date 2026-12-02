package com.fdcp.saf.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.fdcp.saf.dto.UsuarioDto;
import com.fdcp.saf.model.UsuarioModel;

public interface UsuarioService {
	
	UserDetailsService userDetailsService();
	UsuarioModel createOrGet(UsuarioDto.Response usuario) throws Exception;

}
