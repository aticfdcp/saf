package com.fdcp.saf.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdcp.saf.dto.UsuarioDto;
import com.fdcp.saf.service.authenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping ("/saf/publico")
//@RequestMapping("/publico")
@RequiredArgsConstructor

public class LoginController {
	private final authenticationService authenticationService;

	@PostMapping("/login")
	public ResponseEntity<UsuarioDto.Response> login(@RequestBody UsuarioDto.Login request) {
		try {
			return new ResponseEntity<>(this.authenticationService.login(request), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	/*
	@GetMapping("/getSrfPublico")
	public ResponseEntity<SrfDto.Publico> getSrfPublico(@RequestParam(value = "idSrf") String idSrf) {
		try {
			SrfDto.Publico srf = this.srfService.getSrfPublico(idSrf);
			if (srf.getId().longValue() == 0L) {
				return ResponseEntity.notFound().build();
			}
			return new ResponseEntity<>(srf, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getRdgPublico")
	public ResponseEntity<RdgDto.Publico> getRdgPublico(@RequestParam(value = "idRdg") String idRdg) {
		try {
			RdgDto.Publico rdg = this.rdgService.getRdgPublico(idRdg);
			if (rdg.getId().longValue() == 0L) {
				return ResponseEntity.notFound().build();
			}
			return new ResponseEntity<>(rdg, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getDocumentoPublico")
	public ResponseEntity<RdgDetalleDto.Publico> getDocumentoPublico(@RequestParam(value = "idDetalle") String idDetalle) {
		try {
			RdgDetalleDto.Publico detalle = this.detalleService.getDocumentoPublico(idDetalle);
			if (detalle.getIdDetalle().longValue() == 0L) {
				return ResponseEntity.notFound().build();
			}
			return new ResponseEntity<>(detalle, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}*/
}