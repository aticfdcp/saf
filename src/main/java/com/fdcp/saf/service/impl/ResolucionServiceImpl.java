package com.fdcp.saf.service.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fdcp.saf.config.Personalizer;
import com.fdcp.saf.dao.ResolucionDao;
import com.fdcp.saf.dto.ResolucionDto;
import com.fdcp.saf.model.CarpetaModel;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.model.ResolucionModel;
import com.fdcp.saf.service.CarpetaService;
import com.fdcp.saf.service.EntidadService;
import com.fdcp.saf.service.ResolucionService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResolucionServiceImpl implements ResolucionService{

	private final ResolucionDao resolucionDao;
	private Personalizer personalizer = new Personalizer(); 
	private final EntidadService entidadService;
	private final CarpetaService carpetaService;
	
	
	@Transactional
	public ResolucionModel agregarResolucion(ResolucionDto.Request request) {
		
		String token = UUID.randomUUID().toString();
		ResolucionModel resolucion = new ResolucionModel();
		
		EntidadModel entidad = this.entidadService.getEntidad(request.getIdEntidad());
		CarpetaModel carpeta = this.carpetaService.getCarpeta(request.getIdCarpeta());
		
		if(entidad.getId().longValue()>0L && carpeta.getId().longValue()>0L) {	
			resolucion.setArchivo(request.getArchivo());
			resolucion.setFecha(this.personalizer.getFecha(request.getFecha()));
			resolucion.setGestion(Integer.parseInt(resolucion.getFecha().substring(3)));
			resolucion.setFisico(request.getFisico());
			resolucion.setToken(token);
			resolucion.setDescripcion(request.getDescripcion());
			resolucion.setDescriptor(request.getDescriptor());
			resolucion.setDetalle(request.getDetalle());
			resolucion.setPrefijo(this.personalizer.normalizerName(request.getPrefijo()));
			resolucion.setHoja(request.getHoja());
			resolucion.setEntidad(entidad);
			resolucion.setCarpeta(carpeta);
			this.resolucionDao.save(resolucion);
		}
		return null;
	}
}
