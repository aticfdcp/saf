package com.fdcp.saf.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdcp.saf.dto.TramiteDto;
import com.fdcp.saf.model.TramiteModel;
import com.fdcp.saf.service.TramiteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping ("/saf/user/tramite")
//@RequestMapping("/user/tramite")
@RequiredArgsConstructor
public class TramiteController {
	
	private final TramiteService tramiteService;
	
	@PostMapping("/agregarTramite")
	public ResponseEntity<TramiteModel> agregarTramite(@RequestBody TramiteDto.Request request) {
		try {
			return new ResponseEntity<>(this.tramiteService.agregarTramite(request), HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/agregarCarpeta")
	public ResponseEntity<TramiteModel> agregarCarpeta(@RequestBody TramiteDto.Request request) {
		try {
			return new ResponseEntity<>(this.tramiteService.agregarCarpeta(request), HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getListaTramite")
	public ResponseEntity<List<TramiteDto.Response >> getListaTramite() {
		try {
			return new ResponseEntity<>(this.tramiteService.getListaTramite(), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
