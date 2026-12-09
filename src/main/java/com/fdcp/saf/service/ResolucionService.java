package com.fdcp.saf.service;

import java.util.List;

import com.fdcp.saf.dto.ResolucionDto;
import com.fdcp.saf.model.ResolucionModel;

public interface ResolucionService {
	ResolucionModel agregarResolucion(ResolucionDto.Request request);
	List<ResolucionDto.Lista> getListaResolucionGestion(int gestion);
	ResolucionDto.Lista getResolucion(String token);
	List<ResolucionModel> buscarPorTermino(String termino);

}
