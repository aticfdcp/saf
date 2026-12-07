package com.fdcp.saf.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fdcp.saf.dao.EntidadDao;
import com.fdcp.saf.dto.EntidadDto;
import com.fdcp.saf.model.CarpetaModel;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.service.CarpetaService;
import com.fdcp.saf.service.EntidadService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class EntidadServiceImpl implements EntidadService {
	private final EntidadDao entidadDao;
	private final CarpetaService carpetaService;

	@Transactional
	public EntidadDto.Response agregarEntidad(EntidadDto.Request request) {
		EntidadModel entidad = new EntidadModel();
		String token = UUID.randomUUID().toString();

		entidad.setNombre(request.getNombre());
		entidad.setSigla(request.getSigla());
		entidad.setTipo(request.getTipo());
		entidad.setToken(token);

		this.entidadDao.save(entidad);
		return null;
	}

	@Transactional
	public List<EntidadDto.Response> getEntidad() {
		List<EntidadModel> lista = this.entidadDao.findAll();
		EntidadDto.Response entidad;
		List<EntidadDto.Response> listaEntidad = new ArrayList<EntidadDto.Response>();
		List<CarpetaModel> carpetas = this.carpetaService.getTramite();
		List<CarpetaModel> root = new ArrayList<CarpetaModel>();
		List<CarpetaModel> seccion = new ArrayList<CarpetaModel>();
		for (CarpetaModel carpeta : carpetas) {
			if(carpeta.getTipo().equals("root"))
				root.add(carpeta);
			else
				seccion.add(carpeta);
		}

		for (EntidadModel item : lista) {
			entidad = new EntidadDto.Response();
			entidad.setIdEntidad(item.getId());
			entidad.setNombre(item.getNombre());
			entidad.setSigla(item.getSigla());
			entidad.setTipo(item.getTipo());
			entidad.setToken(item.getToken());
			entidad.setTramites(this.getTramite(root,seccion, item));
			listaEntidad.add(entidad);
		}

		return listaEntidad;
	}

	@Transactional
	public EntidadModel getEntidad(Long idEntidad) {
		EntidadModel entidad = this.entidadDao.findById(idEntidad).orElseGet(() -> {
			EntidadModel nuevo = new EntidadModel();
			nuevo.setId(0L);
			return nuevo;
		});

		return entidad;
	}

	private List<EntidadDto.Tramite> getTramite(List<CarpetaModel> root,List<CarpetaModel> carpetas, EntidadModel entidad) {

		List<EntidadDto.Tramite> tramites = new ArrayList<EntidadDto.Tramite>();
		EntidadDto.Tramite elemento;
		for (CarpetaModel item : root) {
			if (item.getEntidad().getId().longValue() == entidad.getId().longValue()) {
				elemento = new EntidadDto.Tramite();
				elemento.setIdCarpeta(item.getId());
				elemento.setIdTramite(item.getTramite().getId());
				elemento.setIdEntidad(entidad.getId());
				elemento.setNombre(item.getTramite().getTipo());
				elemento.setTipo(entidad.getTipo());
				elemento.setToken(item.getToken());
				tramites.add(elemento);
			}
		}
		
		List<EntidadDto.Tramite> listaCarpeta = null;

		for (EntidadDto.Tramite tramite : tramites) {
			listaCarpeta = new ArrayList<EntidadDto.Tramite>();
			for (CarpetaModel carpeta : carpetas) {
				if (carpeta.getEntidad().getId().longValue() == entidad.getId().longValue()
						&& tramite.getIdTramite().longValue() == carpeta.getRoot().getId().longValue()) {
					elemento = new EntidadDto.Tramite();
					elemento.setIdCarpeta(carpeta.getId());
					elemento.setIdTramite(carpeta.getTramite().getId());
					elemento.setIdEntidad(carpeta.getEntidad().getId());
					elemento.setNombre(carpeta.getTramite().getTipo());
					elemento.setTipo(entidad.getTipo());
					elemento.setToken(carpeta.getToken());
					if (carpeta.getTipo().equals("CARPETA"))
						listaCarpeta.add(elemento);

				}
			}
			tramite.setCarpetas(listaCarpeta);
		}
		
		List<EntidadDto.Tramite> seccion = null;
		 
		for (EntidadDto.Tramite tramite : tramites) {
			
			for (EntidadDto.Tramite carpetaTramite : tramite.getCarpetas()) {
				seccion = new ArrayList<EntidadDto.Tramite>();
				
				for (CarpetaModel carpeta : carpetas) {
					if (carpeta.getEntidad().getId().longValue() == entidad.getId().longValue()
							&& carpetaTramite.getIdTramite().longValue() == carpeta.getRoot().getId().longValue()) {
						elemento = new EntidadDto.Tramite();
						elemento.setIdCarpeta(carpeta.getId());
						elemento.setIdTramite(carpeta.getTramite().getId());
						elemento.setIdEntidad(carpeta.getEntidad().getId());
						elemento.setNombre(carpeta.getTramite().getTipo());
						elemento.setTipo(entidad.getTipo());
						elemento.setToken(carpeta.getToken());
						if (carpeta.getTipo().equals("SECCION"))
							seccion.add(elemento);
					}
				}
				carpetaTramite.setCarpetas(seccion);
			}
		}
		
		return tramites;
	}
}
