package com.fdcp.saf.dto;

import com.fdcp.saf.enums.Estado;

import lombok.Data;

public class EntidadDto {
	
	@Data
	public static class Response{
		private Long idEntidad;
		private String nombre;
		private String sigla;
		private Estado tipo;
		private String token;
	}
	
	@Data
	public static class Request{
		private String nombre;
		private String sigla;
		private Estado tipo;
	}

}
