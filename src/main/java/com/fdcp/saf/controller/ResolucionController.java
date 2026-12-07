package com.fdcp.saf.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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

}
