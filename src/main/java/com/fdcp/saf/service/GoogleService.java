package com.fdcp.saf.service;

import com.fdcp.saf.dto.ResolucionDto;

public interface GoogleService{
	ResolucionDto.ResolucionSearchResponse buscar(String consulta);

}
