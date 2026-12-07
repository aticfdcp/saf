package com.fdcp.saf.service;

import java.util.List;

import com.fdcp.saf.model.CarpetaModel;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.model.TramiteModel;

public interface CarpetaService {
	
	CarpetaModel agregarCarpetaPrincipal(TramiteModel tramite, EntidadModel entidad,String detalle);
	List<CarpetaModel> getTramite();
	CarpetaModel agregarCarpeta(TramiteModel root, TramiteModel tramite, EntidadModel entidad,String detalle, String tipo);
	CarpetaModel getCarpeta(Long idCarpeta);

}
