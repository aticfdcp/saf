package com.fdcp.saf.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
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
public class ResolucionServiceImpl implements ResolucionService {

	private final ResolucionDao resolucionDao;
	private Personalizer personalizer = new Personalizer();
	private final EntidadService entidadService;
	private final CarpetaService carpetaService;

	@Transactional
	public ResolucionModel agregarResolucion(ResolucionDto.Request request) {

		String token = UUID.randomUUID().toString();
		String fecha = this.personalizer.getFecha(request.getFecha());
		int gestion = Integer.parseInt(fecha.substring(0, 4));

		ResolucionModel resolucion = this.resolucionDao.findByNumeroGestion(request.getNumero(), gestion)
				.orElseGet(() -> {
					ResolucionModel nuevo = new ResolucionModel();
					nuevo.setArchivo("nuevo");
					return nuevo;
				});

		if (resolucion.getArchivo().equals("nuevo")) {
			EntidadModel entidad = this.entidadService.getEntidad(request.getIdEntidad());
			CarpetaModel carpeta = this.carpetaService.getCarpeta(request.getIdCarpeta());

			if (entidad.getId().longValue() > 0L && carpeta.getId().longValue() > 0L) {
				resolucion.setArchivo(request.getArchivo());
				resolucion.setFecha(fecha);
				resolucion.setGestion(gestion);

				resolucion.setFisico(request.getFisico());
				resolucion.setToken(token);

				resolucion.setDescripcion(request.getDescripcion());
				resolucion.setDescriptor(request.getDescriptor());
				resolucion.setDetalle(request.getDetalle());
				resolucion.setPrefijo(this.personalizer.normalizerName(request.getPrefijo()));

				resolucion.setHoja(request.getHoja());
				resolucion.setNumero(this.personalizer.normalizerName(request.getNumero()));
				resolucion.setEntidad(entidad);
				resolucion.setCarpeta(carpeta);

				this.resolucionDao.save(resolucion);
			}
		}

		return null;
	}

	@Transactional
	public List<ResolucionDto.Lista> getListaResolucionGestion(int gestion) {
		List<ResolucionDto.Lista> resoluciones = new ArrayList<ResolucionDto.Lista>();
		ResolucionDto.Lista resolucion;
		List<ResolucionModel> lista = this.resolucionDao.findByGestion(gestion);
		List<CarpetaModel> carpetaTramite = this.carpetaService.getTramite();

		for (ResolucionModel res : lista) {
			resolucion = new ResolucionDto.Lista();

			resolucion.setIdResolucion(res.getId());
			resolucion.setToken(res.getToken());
			resolucion.setResolucion("Nº " + res.getNumero() + "/" + res.getGestion());
			resolucion.setHojaRuta(res.getPrefijo() + "-" + res.getHoja());
			resolucion.setFecha(res.getFecha());
			resolucion.setFechaLiteral(this.personalizer.getFechaLiteral(res.getFecha()));
			resolucion.setArchivo(res.getArchivo());
			resolucion.setFisico(res.getFisico());
			resolucion.setEntidad(res.getEntidad().getNombre());
			resolucion.setTipo(res.getEntidad().getTipo());
			resolucion.setTramite(this.getTramite(carpetaTramite, res.getCarpeta()));
			resolucion.setDetalle(res.getDescripcion());
			resoluciones.add(resolucion);
		}

		return resoluciones;
	}

	@Transactional
	public ResolucionDto.Lista getResolucion(String token) {
		ResolucionDto.Lista resolucion = new ResolucionDto.Lista();
		ResolucionModel model = this.resolucionDao.findByToken(token).orElseGet(() -> {
			ResolucionModel nuevo = new ResolucionModel();
			nuevo.setId(0L);
			return nuevo;
		});
		
		resolucion.setIdResolucion(model.getId());
		
		if (model.getId().longValue() > 0L) {
			
			List<CarpetaModel> carpetaTramite = this.carpetaService.getTramite();

			resolucion.setToken(model.getToken());
			resolucion.setResolucion("Nº " + model.getNumero() + "/" + model.getGestion());
			resolucion.setHojaRuta(model.getPrefijo() + "-" + model.getHoja());
			resolucion.setFecha(model.getFecha());
			resolucion.setFechaLiteral(this.personalizer.getFechaLiteral(model.getFecha()));
			resolucion.setArchivo(model.getArchivo());
			resolucion.setFisico(model.getFisico());
			resolucion.setEntidad(model.getEntidad().getNombre());
			resolucion.setTipo(model.getEntidad().getTipo());
			resolucion.setTramite(this.getTramite(carpetaTramite, model.getCarpeta()));
			resolucion.setDetalle(model.getDescripcion());
		}
		return resolucion;
	}
	
	@Transactional
	public List<ResolucionModel> buscarPorTermino(String termino) {
	    return resolucionDao.buscarPorTermino(termino);
	}

	private String getTramite(List<CarpetaModel> lista, CarpetaModel carpeta) {

		CarpetaModel actual = lista.stream().filter(r -> Objects.equals(r.getId(), carpeta.getId())).findFirst()
				.orElse(null);

		if (actual == null) {
			return "ID no encontrado";
		}
		List<String> resultado = new ArrayList<>();
		Set<Long> visitados = new HashSet<>();
		// Mantener la misma entidad durante el recorrido
		Long entidadActual = actual.getEntidad().getId();
		while (actual != null) {

			// Evitar ciclos infinitos
			if (!visitados.add(actual.getId())) {
				break;
			}

			// Almacenar el tipo del trámite actual
			resultado.add(String.valueOf(actual.getTramite().getTipo()));

			// Comprobar si tiene un trámite padre
			if (actual.getRoot() == null || actual.getRoot().getId() == null) {
				break;
			}

			Long rootBuscado = actual.getRoot().getId();

			// Buscar la carpeta que contiene el trámite padre
			CarpetaModel padre = lista.stream().filter(r -> Objects.equals(r.getTramite().getId(), rootBuscado)
					&& Objects.equals(r.getEntidad().getId(), entidadActual)).findFirst().orElse(null);

			// Si no encontramos el padre, terminamos
			if (padre == null) {
				break;
			}

			actual = padre;
		}
		Collections.reverse(resultado);
		return String.join(" |->", resultado);
	}
}
