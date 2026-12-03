package com.fdcp.saf.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdcp.saf.dto.EntidadDto;
import com.fdcp.saf.service.EntidadService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping ("/saf/user/entidad")
//@RequestMapping("/user/entidad")
@RequiredArgsConstructor
public class EntidadController {
	private final EntidadService entidadService;
	
	@PostMapping("/agregarEntidad")
	public ResponseEntity<EntidadDto.Response> agregarEntidad(@RequestBody EntidadDto.Request request) {
		try {
			return new ResponseEntity<>(this.entidadService.agregarEntidad(request), HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getEntidad")
	public ResponseEntity<List<EntidadDto.Response>> getEntidad() {
		try {
			return new ResponseEntity<>(this.entidadService.getEntidad(), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
