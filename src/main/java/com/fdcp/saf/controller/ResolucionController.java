package com.fdcp.saf.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fdcp.saf.dto.ResolucionDto;
import com.fdcp.saf.model.ResolucionModel;
import com.fdcp.saf.service.ResolucionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/saf/user/resolucion")
//@RequestMapping("/user/resolucion")
@RequiredArgsConstructor
public class ResolucionController {
	private final ResolucionService resolucionService;

	@PostMapping("/agregarResolucion")
	public ResponseEntity<ResolucionModel> agregarResolucion(@RequestBody ResolucionDto.Request request) {
		try {
			return new ResponseEntity<>(this.resolucionService.agregarResolucion(request), HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@GetMapping("/getListaResolucionGestion")
	public ResponseEntity<List<ResolucionDto.Lista>> getListaResolucionGestion(@RequestParam (value="gestion") int gestion) {
		try {
			return new ResponseEntity<>(this.resolucionService.getListaResolucionGestion(gestion), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getResolucion")
	public ResponseEntity<ResolucionDto.Lista> getResolucion(@RequestParam (value="token") String token) {
		try {
			return new ResponseEntity<>(this.resolucionService.getResolucion(token), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
