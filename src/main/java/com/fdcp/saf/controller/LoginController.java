package com.fdcp.saf.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fdcp.saf.dto.ResolucionDto;
import com.fdcp.saf.dto.UsuarioDto;
import com.fdcp.saf.service.GoogleService;
import com.fdcp.saf.service.ResolucionService;
import com.fdcp.saf.service.authenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping ("/saf/publico")
//@RequestMapping("/publico")
@RequiredArgsConstructor

public class LoginController {
	private final authenticationService authenticationService;
	private final ResolucionService resolucionService;
	private final GoogleService googleService;
	
	@PostMapping("/login")
	public ResponseEntity<UsuarioDto.Response> login(@RequestBody UsuarioDto.Login request) {
		try {
			return new ResponseEntity<>(this.authenticationService.login(request), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/buscar")
    public ResponseEntity<ResolucionDto.ResolucionSearchResponse> buscar(@RequestParam(name = "q") String consulta) {

        ResolucionDto.ResolucionSearchResponse resultado =this.googleService.buscar(consulta);

        return ResponseEntity.ok(resultado);
    }
	
	@GetMapping("/getResolucionPublico")
	public ResponseEntity<ResolucionDto.Lista> getResolucion(@RequestParam (value="token") String token) {
		try {
			return new ResponseEntity<>(this.resolucionService.getResolucion(token), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}