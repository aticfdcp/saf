package com.fdcp.saf.service;

import java.util.List;

import com.fdcp.saf.dto.EntidadDto;
import com.fdcp.saf.model.EntidadModel;

public interface EntidadService {
	
	EntidadDto.Response agregarEntidad(EntidadDto.Request request);
	List<EntidadDto.Response> getEntidad();
	EntidadModel getEntidad(Long idEntidad);

}
