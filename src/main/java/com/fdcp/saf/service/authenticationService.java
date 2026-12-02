package com.fdcp.saf.service;

import com.fdcp.saf.dto.UsuarioDto;

public interface authenticationService {
	UsuarioDto.Response login(UsuarioDto.Login request);
}
