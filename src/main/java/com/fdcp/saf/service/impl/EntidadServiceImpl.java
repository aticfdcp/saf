package com.fdcp.saf.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fdcp.saf.dao.EntidadDao;
import com.fdcp.saf.dto.EntidadDto;
import com.fdcp.saf.model.EntidadModel;
import com.fdcp.saf.service.EntidadService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class EntidadServiceImpl implements EntidadService{
	private final EntidadDao entidadDao;
	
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
		List<EntidadDto.Response>listaEntidad = new ArrayList<EntidadDto.Response>();
		for(EntidadModel item: lista) {
			entidad = new EntidadDto.Response();
			entidad.setIdEntidad(item.getId());
			entidad.setNombre(item.getNombre());
			entidad.setSigla(item.getSigla());
			entidad.setTipo(item.getTipo());
			entidad.setToken(item.getToken());
			
			listaEntidad.add(entidad);
		}
		
		return listaEntidad;
	}
	
	@Transactional
	public EntidadModel getEntidad(Long idEntidad) {
		EntidadModel entidad = this.entidadDao.findById(idEntidad).orElseGet(()->{
			EntidadModel nuevo = new EntidadModel();
			nuevo.setId(0L);
			return nuevo;
		});
		
		return entidad;
	}
}
