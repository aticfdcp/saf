package com.fdcp.saf.service;

import com.fdcp.saf.dto.TramiteDto;
import com.fdcp.saf.model.TramiteModel;

public interface TramiteService {
	TramiteModel agregarTramite(TramiteDto.Request request);

}
