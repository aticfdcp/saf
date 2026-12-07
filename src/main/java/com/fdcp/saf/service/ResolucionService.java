package com.fdcp.saf.service;

import com.fdcp.saf.dto.ResolucionDto;
import com.fdcp.saf.model.ResolucionModel;

public interface ResolucionService {
	ResolucionModel agregarResolucion(ResolucionDto.Request request);

}
