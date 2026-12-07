package com.fdcp.saf.service;

import java.util.List;

import com.fdcp.saf.dto.TramiteDto;
import com.fdcp.saf.model.TramiteModel;

public interface TramiteService {
	TramiteModel agregarTramite(TramiteDto.Request request);
	TramiteModel agregarCarpeta(TramiteDto.Request request);
	List<TramiteDto.Response> getListaTramite();

}
