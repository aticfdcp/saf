package com.fdcp.saf.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fdcp.saf.dao.CarpetaDao;
import com.fdcp.saf.model.CarpetaModel;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.model.TramiteModel;
import com.fdcp.saf.service.CarpetaService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarpetaServiceImpl implements CarpetaService{
	private final CarpetaDao carpetaDao;
	
	@Transactional
	public CarpetaModel agregarCarpetaPrincipal(TramiteModel tramite, EntidadModel entidad,String detalle) {
		
		String token = UUID.randomUUID().toString();
		CarpetaModel carpeta = new CarpetaModel();
		
		carpeta.setEntidad(entidad);
		carpeta.setTramite(tramite);
		carpeta.setToken(token);
		carpeta.setDetalle(detalle);
		carpeta.setTipo("root");
		carpeta.setRoot(null);
		this.carpetaDao.save(carpeta);
		
		return null;
	}
	
	@Transactional
	public CarpetaModel agregarCarpeta(TramiteModel root, TramiteModel tramite, EntidadModel entidad,String detalle, String tipo) {
		
		String token = UUID.randomUUID().toString();
		CarpetaModel carpeta = new CarpetaModel();
		
		carpeta.setEntidad(entidad);
		carpeta.setTramite(tramite);
		carpeta.setToken(token);
		carpeta.setDetalle(detalle);
		carpeta.setTipo(tipo);
		carpeta.setRoot(root);
		
		this.carpetaDao.save(carpeta);
		
		return null;
	}
	
	@Transactional
	public List<CarpetaModel> getTramite() {
		
		List<CarpetaModel> carpetas = this.carpetaDao.findAll();
		
		return carpetas;
	}
	
	@Transactional
	public CarpetaModel getCarpeta(Long idCarpeta) {
		CarpetaModel carpeta = this.carpetaDao.findById(idCarpeta).orElseGet(() -> {
			CarpetaModel nuevo = new CarpetaModel();
			nuevo.setId(0L);
			return nuevo;
		});

		return carpeta;
	}

}
