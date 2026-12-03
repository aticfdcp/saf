package com.fdcp.saf.service.impl;

import org.springframework.stereotype.Service;

import com.fdcp.saf.config.Personalizer;
import com.fdcp.saf.dao.TramiteDao;
import com.fdcp.saf.dto.TramiteDto;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.model.TramiteModel;
import com.fdcp.saf.service.EntidadService;
import com.fdcp.saf.service.TramiteService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TramiteServiceImpl implements TramiteService{
	
	private final TramiteDao tramiteDao;
	private final EntidadService entidadService;
	private Personalizer personalizer = new Personalizer(); 
	
	@Transactional
	public TramiteModel agregarTramite(TramiteDto.Request request) {
		String tipo = this.personalizer.normalizerName(request.getTipo());
		TramiteModel tramite = this.tramiteDao.findByTipo(tipo).orElseGet(()->{
			TramiteModel nuevo = new TramiteModel();
			nuevo.setId(0L);
			return nuevo;
		});
		
		if(tramite.getId().longValue()== 0L) {
			
			EntidadModel entidad = this.entidadService.getEntidad(request.getIdEntidad());
			if(entidad.getId().longValue()>0L) {
				tramite.setEstado(true);
				tramite.setTipo(tipo);
				tramite.setEntidad(entidad);
				tramite.setTramitePadre(null);
				this.tramiteDao.save(tramite);
			}
		}
		return null;
	}

}
