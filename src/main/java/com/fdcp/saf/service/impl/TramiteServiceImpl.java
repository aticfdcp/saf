package com.fdcp.saf.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fdcp.saf.config.Personalizer;
import com.fdcp.saf.dao.TramiteDao;
import com.fdcp.saf.dto.TramiteDto;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.model.TramiteModel;
import com.fdcp.saf.service.CarpetaService;
import com.fdcp.saf.service.EntidadService;
import com.fdcp.saf.service.TramiteService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TramiteServiceImpl implements TramiteService {

	private final TramiteDao tramiteDao;
	private final EntidadService entidadService;
	private final CarpetaService carpetaService;
	private Personalizer personalizer = new Personalizer();

	@Transactional
	public TramiteModel agregarTramite(TramiteDto.Request request) {
		String nombre = this.personalizer.normalizerName(request.getNombre());
		String token = UUID.randomUUID().toString();

		EntidadModel entidad = this.entidadService.getEntidad(request.getIdEntidad());

		TramiteModel tramite = this.tramiteDao.findByTipo(nombre).orElseGet(() -> {
			TramiteModel nuevo = new TramiteModel();
			nuevo.setTipo("nuevo");
			return nuevo;
		});

		if (tramite.getTipo().equals("nuevo")) {
			tramite.setEstado(true);
			tramite.setTipo(nombre);
			tramite.setToken(token);
			this.tramiteDao.save(tramite);
		}
		if (entidad.getId().longValue() > 0L) {
			this.carpetaService.agregarCarpetaPrincipal(tramite, entidad, request.getDetalle());
		}

		return null;
	}

	@Transactional
	public TramiteModel agregarCarpeta(TramiteDto.Request request) {
		String nombre = this.personalizer.normalizerName(request.getNombre());
		String token = UUID.randomUUID().toString();

		TramiteModel tramite = this.tramiteDao.findByTipo(nombre).orElseGet(() -> {
			TramiteModel nuevo = new TramiteModel();
			nuevo.setTipo("nuevo");
			return nuevo;
		});// para buscar el tramite

		TramiteModel root = this.tramiteDao.findById(request.getIdTramite()).orElseGet(() -> {
			TramiteModel nuevo = new TramiteModel();
			nuevo.setId(0L);
			return nuevo;
		});

		EntidadModel entidad = this.entidadService.getEntidad(request.getIdEntidad());

		if (root.getId().longValue() > 0L && entidad.getId().longValue() > 0L) {
			if (tramite.getTipo().equals("nuevo")) {
				tramite.setEstado(true);
				tramite.setTipo(nombre);
				tramite.setToken(token);
				this.tramiteDao.save(tramite);
			}

			this.carpetaService.agregarCarpeta(root, tramite, entidad, request.getDetalle(), request.getTipo());

		}

		return null;
	}

	@Transactional
	public List<TramiteDto.Response> getListaTramite() {
		List<TramiteDto.Response> tramites = new ArrayList<TramiteDto.Response>();
		List<TramiteModel> lista = this.tramiteDao.findAll();

		TramiteDto.Response elemento;
		for (TramiteModel value : lista) {
			elemento = new TramiteDto.Response();
			elemento.setIdTramite(value.getId());
			elemento.setNombre(value.getTipo());
			elemento.setToken(value.getToken());
			tramites.add(elemento);
		}
		return tramites;
	}

}
